package com.example.demo.service;

import com.example.demo.dto.PaymentInfo;
import com.example.demo.dto.Purchase;
import com.example.demo.dto.PurchaseResponse;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;

import java.net.InterfaceAddress;

public interface CheckoutService {
    /**
     * Saves the customer's order and returns a tracking number.
     * @param purchase the customer's purchase information
     * @return the response with the order tracking number
     */
    PurchaseResponse placeOrder(Purchase purchase) ;

    /**
     * Create a payment intent so the customer can pay with stripe
     * @param paymentInfo the customer's payment information
     * @return the Stripe payment intent
     * @throws StripeException when stripe can't create the payment
     */
    PaymentIntent createPaymentIntent(PaymentInfo paymentInfo) throws StripeException;
}
