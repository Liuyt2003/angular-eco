package com.example.demo.strategy;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the core pricing behavior of the Strategy pattern.
 */
class DiscountStrategyTest {

    @Test
    void regularCustomerPaysFullPrice() {
        Discount discount = new NoDiscount();

        assertEquals(new BigDecimal("100.00"),
                discount.applyDiscount(new BigDecimal("100.00")));
    }

    @Test
    void studentCustomerReceivesDiscount() {
        Discount discount = new StudentDiscount();

        assertEquals(new BigDecimal("69.00"),
                discount.applyDiscount(new BigDecimal("100.00")));
    }

    @Test
    void vipCustomerReceivesDiscount() {
        Discount discount = new VIPDiscount();

        assertEquals(new BigDecimal("50.00"),
                discount.applyDiscount(new BigDecimal("100.00")));
    }

    @Test
    void studentDiscountRoundsToTwoDecimalPlaces() {
        Discount discount = new StudentDiscount();

        assertEquals(new BigDecimal("13.79"),
                discount.applyDiscount(new BigDecimal("19.99")));
    }

    @Test
    void vipDiscountRoundsToTwoDecimalPlaces() {
        Discount discount = new VIPDiscount();

        assertEquals(new BigDecimal("10.00"),
                discount.applyDiscount(new BigDecimal("19.99")));
    }

    @Test
    void shoppingCartCanSwitchStrategiesAtRuntime() {
        ShoppingCart cart = new ShoppingCart(new NoDiscount());
        BigDecimal price = new BigDecimal("100.00");

        assertEquals(new BigDecimal("100.00"), cart.checkout(price));

        cart.setDiscountStrategy(new StudentDiscount());
        assertEquals(new BigDecimal("69.00"), cart.checkout(price));

        cart.setDiscountStrategy(new VIPDiscount());
        assertEquals(new BigDecimal("50.00"), cart.checkout(price));
    }

    @Test
    void zeroPriceRemainsZero() {
        ShoppingCart cart = new ShoppingCart(new VIPDiscount());

        assertEquals(new BigDecimal("0.00"),
                cart.checkout(new BigDecimal("0.00")));
    }

    @Test
    void negativePriceIsRejected() {
        ShoppingCart cart = new ShoppingCart(new NoDiscount());

        assertThrows(IllegalArgumentException.class,
                () -> cart.checkout(new BigDecimal("-10.00")));
    }

    @Test
    void nullPriceIsRejected() {
        ShoppingCart cart = new ShoppingCart(new NoDiscount());

        assertThrows(NullPointerException.class,
                () -> cart.checkout(null));
    }

    @Test
    void nullStrategyIsRejected() {
        assertThrows(NullPointerException.class,
                () -> new ShoppingCart(null));
    }

    @Test
    void switchingToNullStrategyIsRejected() {
        ShoppingCart cart = new ShoppingCart(new NoDiscount());

        assertThrows(NullPointerException.class,
                () -> cart.setDiscountStrategy(null));
    }
}
