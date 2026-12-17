package Task17_JavaThreads.LearnerService.src.main.java.org.example.entity;

public class Learner {
    private final int id;
    private final String name;
    private final String email;

    public Learner(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return "Learner{id=" + id + ", name='" + name + "', email='" + email + "'}";
    }
}