package com.example.demo.factory;

import com.example.demo.strategy.*;
import java.util.Objects;

/**
 * Creates discount strategies based on customer categories.
 * Centralizes strategy creation and separates it from
 * checkout business logic.
 */
public final class DiscountFactory {

    private DiscountFactory() {
    }

    /**
     * Creates the appropriate discount strategy.
     *
     * @param customerType the verified customer category
     * @return the corresponding discount strategy
     * @throws NullPointerException if customerType is null
     */
    public static Discount createDiscount(CustomerType customerType) {
        Objects.requireNonNull(customerType, "Customer type is required");

        return switch (customerType) {
            case REGULAR -> new NoDiscount();
            case STUDENT -> new StudentDiscount();
            case VIP -> new VIPDiscount();
        };
    }
}
