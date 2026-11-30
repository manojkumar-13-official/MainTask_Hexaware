public class VehicleRentalSystem {
    public static void main(String[] args) {
        Customer customer1 = new Customer("Arjun", "9876543210");
        Customer customer2 = new Customer("Meera", "9123456780");

        Vehicle car = new InsuredCar("TN01AB1234");
        Vehicle bike = new Bike("TN02CD5678");
        Vehicle van = new InsuredVan("TN03EF9012");

        Rental carRental = new Rental(car, customer1, 3);
        Rental bikeRental = new Rental(bike, customer2, 2);
        Rental vanRental = new Rental(van, customer1, 4);

        BillingService billingService = new BillingService();
        ReceiptPrinter receiptPrinter = new ReceiptPrinter();

        double carTotal = billingService.calculateTotal(carRental, 1, true);
        double bikeTotal = billingService.calculateTotal(bikeRental, 2, false);
        double vanTotal = billingService.calculateTotal(vanRental, 0, true);

        receiptPrinter.printReceipt(carRental, 1, carTotal);
        receiptPrinter.printReceipt(bikeRental, 2, bikeTotal);
        receiptPrinter.printReceipt(vanRental, 0, vanTotal);
    }
}