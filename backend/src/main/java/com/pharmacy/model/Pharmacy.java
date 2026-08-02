package com.pharmacy.model;

import jakarta.persistence.*;

@Entity
@Table(name = "pharmacies")
public class Pharmacy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 255)
    private String location;

    @Column(name = "delivery_time_estimate", nullable = false)
    private Integer deliveryTimeEstimate; // in minutes

    // Constructors
    public Pharmacy() {
    }

    public Pharmacy(String name, String location, Integer deliveryTimeEstimate) {
        this.name = name;
        this.location = location;
        this.deliveryTimeEstimate = deliveryTimeEstimate;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Integer getDeliveryTimeEstimate() {
        return deliveryTimeEstimate;
    }

    public void setDeliveryTimeEstimate(Integer deliveryTimeEstimate) {
        this.deliveryTimeEstimate = deliveryTimeEstimate;
    }
}
