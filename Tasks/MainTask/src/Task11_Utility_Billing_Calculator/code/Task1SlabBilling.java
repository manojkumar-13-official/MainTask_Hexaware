public class Task1SlabBilling {
    public static double calculateSlabBill(int units) {
        double bill = 0.0;

        if (units > 400) {
            bill += (units - 400) * 7.0;
            units = 400;
        }
        if (units > 200) {
            bill += (units - 200) * 5.0;
            units = 200;
        }
        if (units > 100) {
            bill += (units - 100) * 3.5;
            units = 100;
        }
        if (units > 0) {
            bill += units * 2.0;
        }
        return bill;
    }

    public static void main(String[] args) {
        int[] testUnits = {100, 101, 200, 201, 400, 401};
        for (int u : testUnits) {
            System.out.println("Units: " + u + " -> Bill: ₹ " + calculateSlabBill(u));
        }
    }
}