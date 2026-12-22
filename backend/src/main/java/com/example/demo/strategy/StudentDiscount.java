package com.example.demo.strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Provides a 31 percent discount for eligible students.
 * Students pay 69 percent of the original price.
 */
public class StudentDiscount implements Discount {

    private static final BigDecimal PAYMENT_RATE =
            new BigDecimal("0.69");

    /**
     * Calculates the final price for a student customer.
     *
     * @param price the original price
     * @return 69 percent of the original price
     */
    @Override
    public BigDecimal applyDiscount(BigDecimal price) {
        return price.multiply(PAYMENT_RATE)
                .setScale(2, RoundingMode.HALF_UP);
    }
}
