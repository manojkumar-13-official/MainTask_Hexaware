package Task17_JavaThreads.LearnerService.src.main.java.org.example.dao;

import Task17_JavaThreads.LearnerService.src.main.java.org.example.Util.ConnectionFactory;
import Task17_JavaThreads.LearnerService.src.main.java.org.example.entity.Learner;
import Task17_JavaThreads.LearnerService.src.main.java.org.example.entity.LearnerProgress;
import Task17_JavaThreads.LearnerService.src.main.java.org.example.exception.DataAccessException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class LearnerDao {
    private static final int QUERY_TIMEOUT_SECONDS = 5;
    private static final int MAX_RETRIES = 3;

    // CREATE
    public void create(Learner learner) {
        String sql = "INSERT INTO learners (id, name, email) VALUES (?, ?, ?)";
        executeWithRetry(() -> {
            try (Connection conn = ConnectionFactory.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setQueryTimeout(QUERY_TIMEOUT_SECONDS);
                ps.setInt(1, learner.getId());
                ps.setString(2, learner.getName());
                ps.setString(3, learner.getEmail());
                ps.executeUpdate();
            }
            return null;
        }, "Failed to create learner ID: " + learner.getId());
    }

    // READ
    public Optional<Learner> findById(int id) {
        String sql = "SELECT id, name, email FROM learners WHERE id = ?";
        return executeWithRetry(() -> {
            try (Connection conn = ConnectionFactory.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setQueryTimeout(QUERY_TIMEOUT_SECONDS);
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return Optional.of(new Learner(
                                rs.getInt("id"),
                                rs.getString("name"),
                                rs.getString("email")));
                    }
                }
            }
            return Optional.empty();
        }, "Failed to read learner ID: " + id);
    }

    // UPDATE
    public void update(Learner learner) {
        String sql = "UPDATE learners SET name = ?, email = ? WHERE id = ?";
        executeWithRetry(() -> {
            try (Connection conn = ConnectionFactory.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setQueryTimeout(QUERY_TIMEOUT_SECONDS);
                ps.setString(1, learner.getName());
                ps.setString(2, learner.getEmail());
                ps.setInt(3, learner.getId());
                ps.executeUpdate();
            }
            return null;
        }, "Failed to update learner ID: " + learner.getId());
    }

    // DELETE
    public void delete(int id) {
        String sql = "DELETE FROM learners WHERE id = ?";
        executeWithRetry(() -> {
            try (Connection conn = ConnectionFactory.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setQueryTimeout(QUERY_TIMEOUT_SECONDS);
                ps.setInt(1, id);
                ps.executeUpdate();
            }
            return null;
        }, "Failed to delete learner ID: " + id);
    }

    // TASK 2: Read from view vw_learner_progress
    public Optional<LearnerProgress> getProgressById(int learnerId) {
        String sql = "SELECT id, name, course_name, completion_pct FROM vw_learner_progress WHERE id = ?";
        return executeWithRetry(() -> {
            try (Connection conn = ConnectionFactory.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setQueryTimeout(QUERY_TIMEOUT_SECONDS);
                ps.setInt(1, learnerId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return Optional.of(new LearnerProgress(
                                rs.getInt("id"),
                                rs.getString("name"),
                                rs.getString("course_name"),
                                rs.getInt("completion_pct")));
                    }
                }
            }
            return Optional.empty();
        }, "Failed to load progress for learner ID: " + learnerId);
    }

    public List<LearnerProgress> getAllProgress() {
        String sql = "SELECT id, name, course_name, completion_pct FROM vw_learner_progress";
        return executeWithRetry(() -> {
            List<LearnerProgress> list = new ArrayList<>();
            try (Connection conn = ConnectionFactory.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                ps.setQueryTimeout(QUERY_TIMEOUT_SECONDS);
                while (rs.next()) {
                    list.add(new LearnerProgress(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("course_name"),
                            rs.getInt("completion_pct")));
                }
            }
            return list;
        }, "Failed to read vw_learner_progress");
    }

    // TASK 2: Single updates (for comparison)
    public long updateProgressIndividually(List<LearnerProgress> updates) {
        String sql = "UPDATE learner_progress SET completion_pct = ? WHERE learner_id = ?";
        long start = System.currentTimeMillis();
        executeWithRetry(() -> {
            try (Connection conn = ConnectionFactory.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                for (LearnerProgress lp : updates) {
                    ps.setInt(1, lp.getCompletionPct());
                    ps.setInt(2, lp.getLearnerId());
                    ps.executeUpdate();
                }
            }
            return null;
        }, "Failed during individual progress updates");
        return System.currentTimeMillis() - start;
    }

    // TASK 2: Batch updates using addBatch / executeBatch
    public long updateProgressBatch(List<LearnerProgress> updates) {
        String sql = "UPDATE learner_progress SET completion_pct = ? WHERE learner_id = ?";
        long start = System.currentTimeMillis();
        executeWithRetry(() -> {
            try (Connection conn = ConnectionFactory.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                conn.setAutoCommit(false); // Wrap batch in a single transaction
                ps.setQueryTimeout(QUERY_TIMEOUT_SECONDS);
                for (LearnerProgress lp : updates) {
                    ps.setInt(1, lp.getCompletionPct());
                    ps.setInt(2, lp.getLearnerId());
                    ps.addBatch();
                }
                ps.executeBatch();
                conn.commit();
            }
            return null;
        }, "Failed during batch progress updates");
        return System.currentTimeMillis() - start;
    }

    // TASK 4: Retry logic for transient SQLException / timeouts (never logs passwords or URLs)
    @FunctionalInterface
    private interface SqlOperation<T> {
        T execute() throws SQLException;
    }

    private <T> T executeWithRetry(SqlOperation<T> op, String contextMessage) {
        int attempt = 0;
        while (true) {
            try {
                attempt++;
                return op.execute();
            } catch (SQLTimeoutException e) {
                if (attempt >= MAX_RETRIES) {
                    throw new DataAccessException(contextMessage + " (timed out after " + attempt + " attempts)", e);
                }
                sleepBeforeRetry(attempt);
            } catch (SQLException e) {
                // Retry only on transient errors (e.g., SQLState starting with 08 = connection issue, 40 = deadlock/rollback)
                String state = e.getSQLState() != null ? e.getSQLState() : "";
                boolean isTransient = state.startsWith("08") || state.startsWith("40");
                if (!isTransient || attempt >= MAX_RETRIES) {
                    // Notice: only log SQLState and error code, never connection strings or passwords
                    System.err.println("DB Error [" + contextMessage + "] SQLState=" + state + ", Code=" + e.getErrorCode());
                    throw new DataAccessException(contextMessage, e);
                }
                sleepBeforeRetry(attempt);
            }
        }
    }

    private void sleepBeforeRetry(int attempt) {
        try {
            Thread.sleep(200L * attempt);
        } catch (InterruptedException ie) {
            Thread.currentThread().interrupt();
            throw new DataAccessException("Operation interrupted during retry", ie);
        }
    }
}
