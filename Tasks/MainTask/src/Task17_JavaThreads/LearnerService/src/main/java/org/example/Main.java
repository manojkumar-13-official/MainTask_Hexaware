package Task17_JavaThreads.LearnerService.src.main.java.org.example;

import Task17_JavaThreads.LearnerService.src.main.java.org.example.dao.ConcurrentProgressLoader;
import Task17_JavaThreads.LearnerService.src.main.java.org.example.dao.LearnerDao;
import Task17_JavaThreads.LearnerService.src.main.java.org.example.entity.Learner;
import Task17_JavaThreads.LearnerService.src.main.java.org.example.entity.LearnerProgress;


import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        LearnerDao dao = new LearnerDao();

        // Task 1: CRUD Demo
        Learner learner = new Learner(1001, "Ananya", "ananya@example.com");
        dao.create(learner);
        System.out.println("Created & Read: " + dao.findById(1001));
        dao.update(new Learner(1001, "Ananya K.", "ananya.k@example.com"));
        System.out.println("Updated: " + dao.findById(1001));
        dao.delete(1001);

        // Task 2: Batch Update vs Individual Update (500 rows)
        List<LearnerProgress> updates = new ArrayList<>();
        for (int i = 1; i <= 500; i++) {
            updates.add(new LearnerProgress(i, "Learner " + i, "Java", (i % 100) + 1));
        }

        long singleTime = dao.updateProgressIndividually(updates);
        long batchTime = dao.updateProgressBatch(updates);
        System.out.println("Individual 500 updates time: " + singleTime + " ms");
        System.out.println("Batch 500 updates time:      " + batchTime + " ms");

        // Task 3: Load 50 learners concurrently
        List<Integer> fiftyIds = new ArrayList<>();
        for (int i = 1; i <= 50; i++) {
            fiftyIds.add(i);
        }
        ConcurrentProgressLoader loader = new ConcurrentProgressLoader(dao);
        long start = System.currentTimeMillis();
        List<LearnerProgress> loaded = loader.loadProgressConcurrently(fiftyIds);
        System.out.println("Concurrently loaded " + loaded.size() + " learners in "
                + (System.currentTimeMillis() - start) + " ms");
    }
}