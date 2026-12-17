package Task17_JavaThreads.LearnerService.src.main.java.org.example.dao;


import Task17_JavaThreads.LearnerService.src.main.java.org.example.entity.LearnerProgress;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.*;
public class ConcurrentProgressLoader {
    private final LearnerDao dao;

    public ConcurrentProgressLoader(LearnerDao dao) {
        this.dao = dao;
    }

    public List<LearnerProgress> loadProgressConcurrently(List<Integer> learnerIds) {
        ExecutorService executor = Executors.newFixedThreadPool(10);
        List<Future<Optional<LearnerProgress>>> futures = new ArrayList<>();

        for (int id : learnerIds) {
            Callable<Optional<LearnerProgress>> task = () -> dao.getProgressById(id);
            futures.add(executor.submit(task));
        }

        List<LearnerProgress> results = new ArrayList<>();
        for (Future<Optional<LearnerProgress>> future : futures) {
            try {
                future.get(10, TimeUnit.SECONDS).ifPresent(results::add);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Thread interrupted while loading progress.");
            } catch (ExecutionException | TimeoutException e) {
                System.err.println("Failed to load a learner record concurrently: " + e.getMessage());
            }
        }

        executor.shutdown();
        return results;
    }
}
