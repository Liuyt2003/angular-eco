package com.example.demo.dto;

import lombok.Data;

/**
 * Holds the payment information needed to create a Stripe payment intent.
 */
@Data
public class PaymentInfo {
    private int amount;
    private String currency;
    private String receiptEmail;
}
