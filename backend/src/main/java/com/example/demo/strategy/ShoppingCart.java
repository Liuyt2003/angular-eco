package com.example.demo.strategy;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Acts as the context of the Strategy design pattern.
 * Delegates price calculations to a configurable
 * discount strategy.
 */
public class ShoppingCart {

    private Discount discount;

    /**
     * Creates a shopping cart with an initial discount strategy.
     *
     * @param discount the initial discount strategy
     */
    public ShoppingCart(Discount discount) {
        this.discount = Objects.requireNonNull(discount);
    }

    /**
     * Changes the discount strategy at runtime.
     *
     * @param discount the new discount strategy
     */
    public void setDiscountStrategy(Discount discount) {
        this.discount = Objects.requireNonNull(discount);
    }

    /**
     * Calculates the final checkout price using the
     * currently selected discount strategy.
     *
     * @param price the original total price
     * @return the final price after discount
     * @throws IllegalArgumentException if the price is negative
     */
    public BigDecimal checkout(BigDecimal price) {
        Objects.requireNonNull(price);

        if (price.signum() < 0) {
            throw new IllegalArgumentException(
                    "Price cannot be negative");
        }

        return discount.applyDiscount(price);
    }
}
