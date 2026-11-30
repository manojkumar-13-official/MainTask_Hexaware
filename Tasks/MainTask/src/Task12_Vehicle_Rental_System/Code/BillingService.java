class BillingService {
    public double calculateTotal(Rental rental, int lateDays, boolean includeInsurance) {
        double baseAmount = rental.calculateRentalAmount();
        double lateAmount = rental.getVehicle().lateFee(lateDays);
        double insuranceAmount = 0.0;

        if (includeInsurance && rental.getVehicle() instanceof Insurable insurable) {
            insuranceAmount = insurable.calculateInsuranceFee(rental.getDaysUsed());
        }
        return baseAmount + lateAmount + insuranceAmount;
    }
}