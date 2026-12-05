import java.time.LocalDateTime;

public class Ticket {
    private int ticketNumber;
    private String user;
    private String category;
    private String summary;
    private int priority; // Higher number = higher priority (e.g., 5 = Critical, 1 = Low)
    private LocalDateTime createdAt;
    private boolean resolved;

    public Ticket() {
    }

    public Ticket(int ticketNumber, String user, String category, String summary, int priority, LocalDateTime createdAt, boolean resolved) {
        this.ticketNumber = ticketNumber;
        this.user = user;
        this.category = category;
        this.summary = summary;
        this.priority = priority;
        this.createdAt = createdAt;
        this.resolved = resolved;
    }

    public int getTicketNumber() {
        return ticketNumber;
    }

    public void setTicketNumber(int ticketNumber) {
        this.ticketNumber = ticketNumber;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isResolved() {
        return resolved;
    }

    public void setResolved(boolean resolved) {
        this.resolved = resolved;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "ticketNumber=" + ticketNumber +
                ", user='" + user + '\'' +
                ", category='" + category + '\'' +
                ", summary='" + summary + '\'' +
                ", priority=" + priority +
                ", createdAt=" + createdAt +
                ", resolved=" + resolved +
                '}';
    }
}
