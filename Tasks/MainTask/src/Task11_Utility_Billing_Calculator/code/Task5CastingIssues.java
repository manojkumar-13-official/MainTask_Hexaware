public class Task5CastingIssues {
    public static void main(String[] args) {
        int totalBill = 203;
        int months = 2;
        int wrongAvg = totalBill / months;
        double rightAvg = (double) totalBill / months;
        System.out.println("Int division: " + wrongAvg + " | Double division: " + rightAvg);

        int bigUnits = 2_000_000_000;
        int overflowVal = bigUnits * 2;
        long safeVal = (long) bigUnits * 2;
        System.out.println("Overflow int: " + overflowVal + " | Safe long: " + safeVal);

        double exactCharge = 1562.90;
        int truncated = (int) exactCharge;
        int rounded = (int) Math.round(exactCharge);
        System.out.println("Truncated int: " + truncated + " | Rounded int: " + rounded);
    }
}