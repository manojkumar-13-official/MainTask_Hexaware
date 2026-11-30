abstract class Vehicle {
    private String registrationNumber;
    private VehicleType type;

    public Vehicle(String registrationNumber, VehicleType type) {
        setRegistrationNumber(registrationNumber);
        this.type = type;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        if (registrationNumber == null || registrationNumber.trim().length() < 5) {
            throw new IllegalArgumentException("Invalid registration number");
        }
        this.registrationNumber = registrationNumber.trim().toUpperCase();
    }

    public VehicleType getType() {
        return type;
    }

    public abstract double lateFee(int days);
}

class Car extends Vehicle {
    public Car(String registrationNumber) {

        super(registrationNumber, VehicleType.CAR);
    }

    @Override
    public double lateFee(int days) {
        if (days <= 0) return 0.0;
        return days * 300.0;
    }
}

class Bike extends Vehicle {
    public Bike(String registrationNumber) {

        super(registrationNumber, VehicleType.BIKE);
    }

    @Override
    public double lateFee(int days) {
        if (days <= 0) return 0.0;
        return days * 100.0;
    }
}

class Van extends Vehicle {
    public Van(String registrationNumber) {

        super(registrationNumber, VehicleType.VAN);
    }

    @Override
    public double lateFee(int days) {
        if (days <= 0) return 0.0;
        return days * 500.0;
    }
}