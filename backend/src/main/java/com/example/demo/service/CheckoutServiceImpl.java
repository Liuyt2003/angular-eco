package com.example.demo.service;

import com.example.demo.dao.CustomerRepository;
import com.example.demo.dto.PaymentInfo;
import com.example.demo.dto.Purchase;
import com.example.demo.dto.PurchaseResponse;
import com.example.demo.entity.Customer;
import com.example.demo.entity.Order;
import com.example.demo.entity.OrderItem;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.*;


@Service
public class CheckoutServiceImpl implements CheckoutService {
    /**
     * Repository used to retrieve and save customer information.
     */
    private CustomerRepository customerRepository;

    /**
     * Construct a checkout service with the customer repository
     * and initializes the Stripe API.
     * @param customerRepository repository for customer data
     * @param stripeKey secret key used in Stripe
     */
    public CheckoutServiceImpl(CustomerRepository customerRepository, @Value("${stripe.key.secret}") String stripeKey) {
        this.customerRepository = customerRepository;
        Stripe.apiKey=stripeKey;
    }

    /**
     * Processes a customer's purchase and saves the order
     * Generates a unique tracking number
     * @param purchase indicates customer, order and address information
     * @return a purchase response containing the order tracking number
     */
    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {
        Order order = purchase.getOrder();
        String orderTrackingNumber=generateOrderTrackingNumber();
        order.setOrderTrackingNumber(orderTrackingNumber);


        Set<OrderItem> orderItems = order.getOrderItems();
        orderItems.forEach(orderItem -> order.add(orderItem));

        order.setBillingAddress(purchase.getBillingAddress());
        order.setShippingAddress(purchase.getShippingAddress());

        Customer customer = purchase.getCustomer();

        String theEmail = customer.getEmail();
        Customer customerFromDB=customerRepository.findByEmail(theEmail);

        if (customerFromDB != null) {
            customer=customerFromDB;
        }

        customer.add(order);

        customerRepository.save(customer);

        return new PurchaseResponse(orderTrackingNumber);
    }

    /**
     * Creates a Stripe  payment intent using the provided information
     * Configures the payment amount, currency, automatic payment methods,
     * purchase description, and receipt email.
     * @param paymentInfo payment details
     * @return the payment intent
     * @throws StripeException if Stripe fails to create payment intent
     */

    @Override
    public PaymentIntent createPaymentIntent(PaymentInfo paymentInfo)
            throws StripeException {

        Map<String, Object> params = new HashMap<>();

        params.put("amount", paymentInfo.getAmount());
        params.put("currency", paymentInfo.getCurrency());

        params.put("automatic_payment_methods",
                Map.of("enabled", true));
        params.put("description","Luv2shop purchase");
        params.put("receipt_email",paymentInfo.getReceiptEmail());


        return PaymentIntent.create(params);
    }

    /**
     * Generate a random order tracking number
     * @return a unique tracking number
     */
    private String generateOrderTrackingNumber() {
        return UUID.randomUUID().toString();
    }
}
