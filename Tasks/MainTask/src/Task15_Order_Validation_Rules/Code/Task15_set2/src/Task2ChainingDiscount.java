import java.util.function.Function;

public class Task2ChainingDiscount {
    public static void main(String[] args) {
        Function<Double, Double> earlyBird10 = fee -> {
            System.out.println("Applying Early-Bird 10%");
            return fee * 0.90;
        };
        Function<Double, Double> sibling15 = fee -> {
            System.out.println("Applying Sibling 15%");
            return fee * 0.85;
        };
        Function<Double, Double> scholarship20 = fee -> {
            System.out.println("Applying Scholarship 20%");
            return fee * 0.80;
        };

        double baseFee = 1000.0;

        System.out.println("andThen() : EarlyBird -> Sibling -> Scholarship ---");
        Function<Double, Double> andThenChain = earlyBird10.andThen(sibling15).andThen(scholarship20);
        double res1 = andThenChain.apply(baseFee);
        System.out.println("Final Fee: " + res1);

        System.out.println("\ncompose() : Scholarship -> Sibling -> EarlyBird ---");
        Function<Double, Double> composeChain = earlyBird10.compose(sibling15).compose(scholarship20);
        double res2 = composeChain.apply(baseFee);
        System.out.println("Final Fee: " + res2);
    }
}
