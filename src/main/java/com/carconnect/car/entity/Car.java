package com.carconnect.car.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "car")
@Data
@NoArgsConstructor
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "car_id")
    private Long carId;

    @Column(name = "customer_id", nullable = false)
    private Long customerId; // reference from Customer Service (not a foreign key)

    @Column(name = "car_name", nullable = false)
    private String carName;

    @Column(name = "car_type")
    private String carType;

    @Column(name = "car_variant")
    private String carVariant;

    @Column(name = "car_company")
    private String carCompany;

    @Column(name = "cost")
    private Double cost;
}