import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Task1 {

    static double validateAmount(String value)
            throws InvalidAmountException {

        try {
            double amount = Double.parseDouble(value);

            if (amount < 0) {
                throw new InvalidAmountException(
                        "Amount cannot be negative"
                );
            }

            return amount;

        } catch (NumberFormatException e) {

            throw new InvalidAmountException(
                    "Invalid amount format: " + value, e
            );
        }
    }

    public static void main(String[] args) {

        try (BufferedReader br = new BufferedReader(new FileReader("payments.csv"))) {

            String line;
            br.readLine();
            int success = 0;
            int failure = 0;
            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                try {
                    double amount = validateAmount(data[1]);

                    System.out.println("Valid Payment: " + data[0] + " = " + amount);
                    success++;

                } catch (InvalidAmountException e) {

                    System.out.println("Error: " + e.getMessage());

                    if (e.getCause() != null) {
                        System.out.println("Original Cause: " +e.getCause().getClass().getSimpleName()
                        );
                    }

                    failure++;
                }
            }

            System.out.println("\nSuccessful Rows: " + success);
            System.out.println("Failed Rows: " + failure);

        } catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        }
    }
}