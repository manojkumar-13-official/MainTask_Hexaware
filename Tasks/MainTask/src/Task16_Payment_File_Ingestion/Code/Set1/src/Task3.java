public class Task3 {

    static void processPayment(int amount) throws PaymentException {

        if (amount <= 0) {
            throw new ValidationException("Invalid payment amount");
        }

        if (amount > 10000) {
            throw new ReconciliationException("Payment reconciliation failed");
        }

        System.out.println("Payment processed successfully");
    }

    public static void main(String[] args) {

        try {

            processPayment(-500);

        } catch (ValidationException e) {

            System.out.println("Validation Error: " + e.getMessage());

        } catch (ReconciliationException e) {

            System.out.println("Reconciliation Error: " + e.getMessage());

        } catch (PaymentException e) {

            System.out.println("Payment Error: " + e.getMessage());
        }
    }
}