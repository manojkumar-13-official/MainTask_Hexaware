import java.util.Scanner;

public class Task4LoopsStatementAndReadings {
    public static void main(String[] args) {
        // 1. For loop for a 12-month statement
        System.out.println("--- 12-Month Statement ---");
        int monthlyUnits = 100;
        for (int month = 1; month <= 12; month++) {
            double bill = monthlyUnits * 2.0;
            System.out.println("Month " + month + ": " + monthlyUnits + " units -> ₹" + bill);
        }

        // 2. Do-while loop to read meter readings until 0 is entered
        Scanner scanner = new Scanner(System.in);
        int reading;
        int totalReadings = 0;
        System.out.println("\n--- Enter Meter Readings (enter 0 to stop) ---");
        do {
            System.out.print("Enter reading: ");
            reading = scanner.nextInt();
            if (reading != 0) {
                totalReadings++;
                System.out.println("Recorded reading #" + totalReadings + ": " + reading);
            }
        } while (reading != 0);

        System.out.println("Session ended. Total non-zero readings entered: " + totalReadings);
        scanner.close();
    }
}