package com.example.payment;

public interface PaymentProcessor {
    boolean charge(int amountCents);
}

