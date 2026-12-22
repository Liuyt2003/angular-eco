package com.example.demo.controller;

import com.example.demo.dto.PaymentInfo;
import com.example.demo.dto.Purchase;
import com.example.demo.dto.PurchaseResponse;
import com.example.demo.service.CheckoutService;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.logging.Logger;

/**
 * Handles checkout requests from the frontend,
 * including placing oders and creating Stripe payments.
 */
@RestController
@RequestMapping("/api/checkout")
public class CheckoutController {

    private Logger logger = Logger.getLogger(getClass().getName());
    private CheckoutService checkoutService;

    /**
     * Create the controller with the checkout service.
     * @param checkoutService the service that handles checkout
     */
    public CheckoutController(CheckoutService checkoutService) {
        this.checkoutService = checkoutService;
    }

    /**
     * Receives the customer's purchase and
     * passes it to the checkout service to save the order.
     * @param purchase the customer's purchase information
     * @return the response with the order tracking number
     */

    @PostMapping("/purchase")
    public PurchaseResponse placeOrder(@RequestBody Purchase purchase){
        PurchaseResponse purchaseResponse = checkoutService.placeOrder(purchase);
        return purchaseResponse;
    }

    /**
     * Create a Stripe payment intent and sends it
     * back to the frontend so the customer can complete the payment.
     * @param paymentInfo the customer's payment information
     * @return the payment intent as a JSON reponse
     * @throws StripeException when Stripe can't create the payment intent
     */

    @PostMapping("/payment-intent")
    public ResponseEntity<String> createPaymentIntent(@RequestBody PaymentInfo paymentInfo) throws StripeException {
        logger.info("paymentInfo.amount: " + paymentInfo.getAmount());
        PaymentIntent paymentIntent=checkoutService.createPaymentIntent(paymentInfo);

        String paymentStr=paymentIntent.toJson();
        return new ResponseEntity<>(paymentStr, HttpStatus.OK);
    }
}
