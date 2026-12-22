package com.example.demo.dao;


import com.example.demo.entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

/**
 * Provides access to order data in the database.
 * Used to display a customer's order history.
 */
@RepositoryRestResource
public interface OrderRepository extends JpaRepository<Order, Long> {
    /**
     * Finds orders by customer email, with the newest orders first.
     *
     * @param email the customer's email address
     * @param pageable the pagination information
     * @return a page of the customer's orders
     */
    Page<Order> findByCustomerEmailOrderByDateCreatedDesc(@Param("email") String email, Pageable pageable);
}
