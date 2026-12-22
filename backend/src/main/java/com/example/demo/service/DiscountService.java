package com.example.demo.service;

import com.example.demo.factory.DiscountFactory;
import com.example.demo.strategy.CustomerType;
import com.example.demo.strategy.Discount;
import com.example.demo.strategy.ShoppingCart;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/**
 * Handles discount-related business logic.
 * Uses the factory and Strategy pattern to calculate
 * the final price independently of the controller.
 */
@Service
public class DiscountService {

    /**
     * Calculates the final price for a customer category.
     *
     * @param originalPrice the price before discount
     * @param customerType the customer pricing category
     * @return the final price after discount
     */
    public BigDecimal calculateFinalPrice(
            BigDecimal originalPrice,
            CustomerType customerType) {

        Discount discount =
                DiscountFactory.createDiscount(customerType);

        ShoppingCart cart = new ShoppingCart(discount);

        return cart.checkout(originalPrice);
    }
}
