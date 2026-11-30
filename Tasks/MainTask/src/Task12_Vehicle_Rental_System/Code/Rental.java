class Rental {
    private Vehicle vehicle;
    private Customer customer;
    private int daysUsed;

    public Rental(Vehicle vehicle, Customer customer, int daysUsed) {
        this.vehicle = vehicle;
        this.customer = customer;
        this.daysUsed = Math.max(1, daysUsed);
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public Customer getCustomer() {
        return customer;
    }

    public int getDaysUsed() {
        return daysUsed;
    }

    public double calculateRentalAmount() {
        return daysUsed * vehicle.getType().getDailyRate();
    }
}