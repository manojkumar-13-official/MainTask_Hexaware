package Task17_JavaThreads.LearnerService.src.main.java.org.example.entity;

public class LearnerProgress {
    private final int learnerId;
    private final String name;
    private final String courseName;
    private final int completionPct;

    public LearnerProgress(int learnerId, String name, String courseName, int completionPct) {
        this.learnerId = learnerId;
        this.name = name;
        this.courseName = courseName;
        this.completionPct = completionPct;
    }

    public int getLearnerId() { return learnerId; }
    public String getName() { return name; }
    public String getCourseName() { return courseName; }
    public int getCompletionPct() { return completionPct; }

    @Override
    public String toString() {
        return "LearnerProgress{learnerId=" + learnerId + ", name='" + name +
                "', courseName='" + courseName + "', completionPct=" + completionPct + "}";
    }
}