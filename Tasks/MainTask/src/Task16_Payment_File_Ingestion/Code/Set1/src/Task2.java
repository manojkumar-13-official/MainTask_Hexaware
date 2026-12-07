import java.io.FileReader;
import java.io.IOException;

public class Task2 {

    public static void main(String[] args) {

        try (PaymentReader reader = new PaymentReader(new FileReader("Set1/src/payments.csv")); AuditWriter audit = new AuditWriter()) {

            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println("Reading: " + line);
                audit.write("Processed: " + line);
            }

        } catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        }
    }
}