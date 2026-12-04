public class Task1DiscountRule {
    public static void main(String[] args) {
        DiscountRule earlyBird = fee -> fee * 0.90;
        DiscountRule sibling = fee -> fee * 0.85;
        DiscountRule scholarship = fee -> fee * 0.80;

        double baseFee = 1000.0;
        System.out.println(earlyBird.applyAndFormat(baseFee));
        System.out.println(sibling.applyAndFormat(baseFee));
        System.out.println(scholarship.applyAndFormat(baseFee));
    }
}
