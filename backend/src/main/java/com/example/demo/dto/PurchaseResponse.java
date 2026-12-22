package com.example.demo.dto;

import lombok.Data;

/**
 * After an order is placed,
 * it returns the order tracking number.
 */
@Data
public class PurchaseResponse {
    private final String orderTrackingNumber;
}
