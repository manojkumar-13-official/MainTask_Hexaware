enum VehicleType {
    CAR(1500.0),
    BIKE(500.0),
    VAN(2500.0);

    private final double dailyRate;

    VehicleType(double dailyRate) {
        this.dailyRate = dailyRate;
    }

    public double getDailyRate() {
        return dailyRate;
    }
}