class ReceiptPrinter {
    public void printReceipt(Rental rental, int lateDays, double totalAmount) {
        System.out.println("Customer : " + rental.getCustomer().getName() + " (" + rental.getCustomer().getPhone() + ")");
        System.out.println("Vehicle  : " + rental.getVehicle().getType() + " [" + rental.getVehicle().getRegistrationNumber() + "]");
        System.out.println("Days Used: " + rental.getDaysUsed() + " | Late Days: " + lateDays);
        System.out.println("Total Due: ₹" + totalAmount);
        System.out.println("----------------------------------------");
    }
}