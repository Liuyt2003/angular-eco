package com.example.demo.strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Provides a 50 percent discount for eligible VIP customers.
 */
public class VIPDiscount implements Discount {

    private static final BigDecimal PAYMENT_RATE =
            new BigDecimal("0.50");

    /**
     * Calculates the final price for a VIP customer.
     *
     * @param price the original price
     * @return 50 percent of the original price
     */
    @Override
    public BigDecimal applyDiscount(BigDecimal price) {
        return price.multiply(PAYMENT_RATE)
                .setScale(2, RoundingMode.HALF_UP);
    }
}
