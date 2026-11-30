interface Insurable {
    double calculateInsuranceFee(int days);
}

class InsuredCar extends Car implements Insurable {
    public InsuredCar(String registrationNumber) {
        super(registrationNumber);
    }

    @Override
    public double calculateInsuranceFee(int days) {
        if (days <= 0) return 0.0;
        return days * 200.0;
    }
}

class InsuredVan extends Van implements Insurable {
    public InsuredVan(String registrationNumber) {
        super(registrationNumber);
    }

    @Override
    public double calculateInsuranceFee(int days) {
        if (days <= 0) return 0.0;
        return days * 350.0;
    }
}