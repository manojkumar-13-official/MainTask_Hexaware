import java.util.Optional;
import java.util.function.DoubleBinaryOperator;

public class Task3Refactoring {
    public String cleanCode(String code) {
        return Optional.ofNullable(code)
                .map(String::trim)
                .filter(text -> !text.isEmpty())
                .map(String::toUpperCase)
                .orElse("NONE");
    }

    public double netFee(double fee, double discount) {
        DoubleBinaryOperator calc = (amount, rate) -> amount * (1.0 - Math.max(0.0, rate));
        return calc.applyAsDouble(fee, discount);
    }

    public static void main(String[] args) {
        Task3Refactoring calc = new Task3Refactoring();
        System.out.println(calc.cleanCode("  sib15 "));
        System.out.println(calc.cleanCode(" "));
        System.out.println(calc.cleanCode(null));
        System.out.println(calc.netFee(1000.0, 0.15));
        System.out.println(calc.netFee(1000.0, -0.05));
    }
}