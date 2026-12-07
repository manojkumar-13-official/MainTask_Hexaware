public class AuditWriter implements AutoCloseable {

    public void write(String message) {
        System.out.println("Audit: " + message);
    }

    @Override
    public void close() {
        System.out.println("AuditWriter closed");
    }
}
