public class ScholarshipPolicy {
    private final double rate;

    ScholarshipPolicy(double rate) {
        this.rate = rate;
    }

    double applyScholarship(double fee) {
        return fee * (1.0 - rate);
    }
}
