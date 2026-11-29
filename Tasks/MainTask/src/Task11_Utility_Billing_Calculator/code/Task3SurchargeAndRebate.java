public class Task3SurchargeAndRebate {
    public static double calculateFinalAmount(double baseBill, boolean isLate, boolean isOnline) {
        double surcharge = isLate ? baseBill * 0.10 : 0.0;
        double rebate = isOnline ? baseBill * 0.05 : 0.0;
        return baseBill + surcharge - rebate;
    }

    public static void main(String[] args) {
        System.out.println("On-time + Online (₹200): ₹" + calculateFinalAmount(200.0, false, true));
        System.out.println("Late + Cash/Other (₹203.5): ₹" + calculateFinalAmount(203.5, true, false));
        System.out.println("Late + Online (₹550): ₹" + calculateFinalAmount(550.0, true, true));
    }
}