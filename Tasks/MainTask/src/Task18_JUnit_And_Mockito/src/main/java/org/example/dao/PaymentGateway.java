package org.example.dao;

public interface PaymentGateway {
    boolean charge(double amount);
}
