import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Task5 {

    public static void main(String[] args) {

        List<Payment> payments = Arrays.asList(

                new Payment("P101", "UPI", "SUCCESS", "NONE", 1000),
                new Payment("P102", "CARD", "FAILED", "TIMEOUT", 2000),
                new Payment("P103", "UPI", "FAILED", "INVALID", 500),
                new Payment("P104", "NETBANKING", "SUCCESS", "NONE", 3000),
                new Payment("P105", "CARD", "FAILED", "TIMEOUT", 1500),
                new Payment("P106", "UPI", "SUCCESS", "NONE", 2000),
                new Payment("P107", "NETBANKING", "FAILED", "INVALID", 1000)
        );

        // Count failures per error type

        Map<String, Long> failureCount = payments.stream()
                        .filter(p -> p.status.equals("FAILED"))
                        .collect(Collectors.groupingBy(p -> p.errorType,
                                Collectors.counting()
                        ));

        System.out.println("Failures Per Error Type:");

        failureCount.forEach((type, count) ->
                System.out.println(type + " = " + count)
        );

        // Total amount per payment mode

        Map<String, Double> totalAmount =
                payments.stream()
                        .collect(Collectors.groupingBy(
                                p -> p.mode,
                                Collectors.summingDouble(p -> p.amount)
                        ));

        System.out.println("\nTotal Amount Per Payment Mode:");

        totalAmount.forEach((mode, amount) ->
                System.out.println(mode + " = " + amount)
        );
    }
}