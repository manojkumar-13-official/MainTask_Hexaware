@FunctionalInterface
public interface DiscountRule {
    double apply(double fee);

    default String applyAndFormat(double fee) {
        return "Fee : "+fee+" -- After Discount : "+apply(fee);
    }
}
