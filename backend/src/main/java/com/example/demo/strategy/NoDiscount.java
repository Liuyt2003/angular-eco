package com.example.demo.strategy;

import java.math.BigDecimal;

/**
 * Represents the regular customer pricing strategy.
 * No discount is applied to the original price.
 */
public class NoDiscount implements Discount {

    /**
     * Returns the original price without modification.
     *
     * @param price the original price
     * @return the original price
     */
    @Override
    public BigDecimal applyDiscount(BigDecimal price) {
        return price;
    }
}
