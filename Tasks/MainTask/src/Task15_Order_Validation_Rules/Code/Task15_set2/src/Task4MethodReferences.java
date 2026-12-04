import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.UnaryOperator;

class FeeMath {
    static double roundTwo(double amount) {
        return Math.round(amount * 100.0) / 100.0;
    }
}

// Class whose object will hold a discount rate
class Discount {
    double rate;

    Discount(double rate) {
        this.rate = rate;
    }

    // Takes two Double values (fee, extraDiscount) and returns one Double
    double applyExtra(double fee, double extraDiscount) {
        double totalDiscount = rate + extraDiscount;
        return fee - (fee * totalDiscount);
    }
}

// Simple class to create a receipt object
class Receipt {
    double finalFee;

    Receipt(double finalFee) {
        this.finalFee = finalFee;
    }

    public String toString() {
        return "Final Fee: " + finalFee;
    }
}

public class Task4MethodReferences {
    public static void main(String[] args) {
        Discount discount = new Discount(0.10); // 10% base discount

        // 1. Static method reference: ClassName::staticMethod
        Function<Double, Double> roundOp = FeeMath::roundTwo;

        // 2. Bound instance method reference: objectName::instanceMethod (using BinaryOperator)
        BinaryOperator<Double> discountOp = discount::applyExtra;

        // 3. Unbound instance method reference: ClassName::instanceMethod
        UnaryOperator<String> upperOp = String::toUpperCase;

        // 4. Constructor method reference: ClassName::new
        Function<Double, Receipt> receiptOp = Receipt::new;

        // Using each one directly in main
        String tag = upperOp.apply("earlyBird");
        double discountedFee = discountOp.apply(1000.0, 0.05); // 10% + 5% = 15% off 1000 -> 850.0
        double roundedFee = roundOp.apply(discountedFee);
        Receipt receipt = receiptOp.apply(roundedFee);

        System.out.println("Tag: " + tag);
        System.out.println(receipt);
    }
}