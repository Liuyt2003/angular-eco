package com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * Represents a customer's order,
 * containing the order details, items, customer,
 * and addresses.
 */
@Entity
@Table(name = "orders")
@Getter
@Setter
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "order_tracking_number")
    private String orderTrackingNumber;
    @Column(name = "total_quantity")
    private int totalQuantity;
    @Column(name="total_price")
    private BigDecimal totalPrice;
    @Column(name = "status")
    private String status;
    @Column(name="date_created")
    @CreationTimestamp
    private Date dateCreated;
    @Column(name = "last_updated")
    @UpdateTimestamp
    private Date lastUpdated;

    @OneToMany(cascade = CascadeType.ALL,mappedBy = "order")
    private Set<OrderItem> orderItems=new HashSet<>();


    @ManyToOne
    @JoinColumn(name="customer_id")
    private Customer customer;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "shipping_address_id",referencedColumnName = "id")
    private Address shippingAddress;


    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name="billing_address_id",referencedColumnName = "id")
    private Address billingAddress;


    /**
     * When the item isn't null, add it to the order.
     * @param orderItem the item to add
     */
    public void add(OrderItem orderItem) {
        if(orderItem!=null) {
if(orderItems==null) {
    orderItems=new HashSet<>();
}

            orderItems.add(orderItem);
            orderItem.setOrder(this);
        }
    }
}
