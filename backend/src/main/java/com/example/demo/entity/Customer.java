package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

/**
 * Represents a customer and
 * records personal information and the customer's orders.
 */
@Entity
@Table(name = "customer")
@Getter
@Setter
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "first_name")
    private String firstName;
    @Column(name="last_name")
    private String lastName;
    @Column(name = "email")
    private String email;

    @OneToMany(mappedBy = "customer",cascade = CascadeType.ALL)
    private Set<Order> orders=new HashSet<>();

    /**
     * When the order isn't null,
     * add it to the customer's order list.
     * @param order the order to add
     */
    public void add(Order order) {
        if(order!=null) {
            if(orders==null) {
                orders=new HashSet<>();
            }
            orders.add(order);
            order.setCustomer(this);
        }
    }
}
