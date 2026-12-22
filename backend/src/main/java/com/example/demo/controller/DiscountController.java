package com.example.demo.controller;

import com.example.demo.service.DiscountService;
import com.example.demo.strategy.CustomerType;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.Map;

/**
 * Provides REST endpoints for previewing order discounts.
 * This controller does not authorize discounts or
 * modify actual orders and payments.
 */
@RestController
@RequestMapping("/api/discount")
public class DiscountController {

    private final DiscountService discountService;

    /**
     * Creates the controller using dependency injection.
     *
     * @param discountService the discount business service
     */
    public DiscountController(DiscountService discountService) {
        this.discountService = discountService;
    }

    /**
     * Returns a discount preview for the requested price
     * and customer category.
     *
     * @param price the original price
     * @param customerType the requested pricing category
     * @return the original price, final price and savings
     */
    @GetMapping("/calculate")
    public Map<String, Object> calculateDiscount(
            @RequestParam BigDecimal price,
            @RequestParam CustomerType customerType) {

        if (price.signum() < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Price cannot be negative");
        }

        BigDecimal finalPrice =
                discountService.calculateFinalPrice(
                        price, customerType);

        return Map.of(
                "customerType", customerType.name(),
                "originalPrice", price,
                "finalPrice", finalPrice,
                "savings", price.subtract(finalPrice)
        );
    }
}
