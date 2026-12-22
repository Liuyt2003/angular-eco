package com.example.demo.dao;

import com.example.demo.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Provides access to customer data
 */
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    /**
     * Finds an existing customer by email
     * @param email the customer's email address
     * @return the customer if found, or null otherwise.
     */
    Customer findByEmail(String email);
}
