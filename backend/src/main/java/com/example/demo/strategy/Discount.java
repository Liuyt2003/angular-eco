package com.example.demo.strategy;

import java.math.BigDecimal;

/**
 * Defines an interchangeable pricing strategy for
 * calculating the final price of a shopping cart.
 */
public interface Discount {

    /**
     * Calculates the final price after applying a discount.
     *
     * @param price the original price before discount
     * @return the final price after discount
     */
    BigDecimal applyDiscount(BigDecimal price);
}
