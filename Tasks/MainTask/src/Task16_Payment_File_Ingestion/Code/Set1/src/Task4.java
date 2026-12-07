import java.util.*;
public class Task4 {

    public static void main(String[] args) {

        // Anti-pattern 1: Swallowing Exception

        System.out.println("1. Swallowing Exception:");

        try {

            int amount = Integer.parseInt("abc");

        } catch (NumberFormatException e) {

            System.out.println("Error handled: " + e.getMessage());
        }

        // Anti-pattern 2: Catching Exception Broadly

        System.out.println("\n2. Catching Exception Broadly:");

        try {

            int amount = Integer.parseInt("xyz");

        } catch (NumberFormatException e) {

            System.out.println("Invalid number format: " + e.getMessage());
        }

        System.out.println("\nProgram completed successfully.");
    }
}
