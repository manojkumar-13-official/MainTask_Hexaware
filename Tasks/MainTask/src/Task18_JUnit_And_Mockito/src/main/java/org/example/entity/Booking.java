package org.example.entity;

public class Booking {
    private String id;
    private String customerName;
    private int seats;
    private double amount;
    private String status;

    public Booking(String id, String customerName, int seats, double amount, String status) {
        this.id = id;
        this.customerName = customerName;
        this.seats = seats;
        this.amount = amount;
        this.status = status;
    }

    public String getId() { return id; }
    public String getCustomerName() { return customerName; }
    public int getSeats() { return seats; }
    public double getAmount() { return amount; }
    public String getStatus() { return status; }
}
