package com.example.demo.factory;

import com.example.demo.strategy.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Verifies that the factory creates the appropriate
 * discount strategy for each customer category.
 */
class DiscountFactoryTest {

    @Test
    void createsRegularDiscount() {
        Discount discount =
                DiscountFactory.createDiscount(CustomerType.REGULAR);

        assertInstanceOf(NoDiscount.class, discount);
    }

    @Test
    void createsStudentDiscount() {
        Discount discount =
                DiscountFactory.createDiscount(CustomerType.STUDENT);

        assertInstanceOf(StudentDiscount.class, discount);
    }

    @Test
    void createsVipDiscount() {
        Discount discount =
                DiscountFactory.createDiscount(CustomerType.VIP);

        assertInstanceOf(VIPDiscount.class, discount);
    }

    @Test
    void rejectsNullCustomerType() {
        assertThrows(NullPointerException.class,
                () -> DiscountFactory.createDiscount(null));
    }
}
