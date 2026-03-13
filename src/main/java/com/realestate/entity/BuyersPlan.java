package com.realestate.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "buyers_plans")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BuyersPlan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "plan_name", unique = true)
    private String planName;

    @Column(name = "price")
    private double price;

    @Column(name = "validity_days")
    private int validityDays;

    @Column(name = "created_at")
    private LocalDate createdAt;

    // Constructors, getters, and setters
}

