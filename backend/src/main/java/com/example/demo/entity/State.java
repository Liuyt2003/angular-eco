package com.example.demo.entity;

import jakarta.persistence.*;

import lombok.Data;

/**
 * Represents a state that customers can select in checkout process.
 */
@Entity
@Table(name="state")
@Data
public class State {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private int id;
    @Column(name = "name")
    private String name;
    @ManyToOne
    @JoinColumn(name="country_id")
    private Country country;
}
