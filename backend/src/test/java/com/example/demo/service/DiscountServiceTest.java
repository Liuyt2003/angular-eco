package com.example.demo.service;

import com.example.demo.strategy.CustomerType;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the discount service and its integration
 * with the factory and pricing strategies.
 */
class DiscountServiceTest {

    private final DiscountService service =
            new DiscountService();

    @Test
    void calculatesRegularPrice() {
        assertEquals(new BigDecimal("200.00"),
                service.calculateFinalPrice(
                        new BigDecimal("200.00"),
                        CustomerType.REGULAR));
    }

    @Test
    void calculatesStudentPrice() {
        assertEquals(new BigDecimal("138.00"),
                service.calculateFinalPrice(
                        new BigDecimal("200.00"),
                        CustomerType.STUDENT));
    }

    @Test
    void calculatesVipPrice() {
        assertEquals(new BigDecimal("100.00"),
                service.calculateFinalPrice(
                        new BigDecimal("200.00"),
                        CustomerType.VIP));
    }

    @Test
    void rejectsNegativePrice() {
        assertThrows(IllegalArgumentException.class,
                () -> service.calculateFinalPrice(
                        new BigDecimal("-20.00"),
                        CustomerType.VIP));
    }

    @Test
    void rejectsNullCustomerType() {
        assertThrows(NullPointerException.class,
                () -> service.calculateFinalPrice(
                        new BigDecimal("200.00"), null));
    }
}
