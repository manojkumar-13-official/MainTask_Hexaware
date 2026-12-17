package Task17_JavaThreads.LearnerService.src.main.java.org.example.exception;

public class DataAccessException extends RuntimeException {
    public DataAccessException(String message,Throwable cause) {
        super(message,cause);
    }
}
