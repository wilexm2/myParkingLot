package com.example.parkingLotManagement.entity;

import jakarta.persistence.*;

@Entity
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)

    private Long id;

    @Column(unique = true, nullable = false)
    private String licensePlate;


    private String brand;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) {this.id = id; }
    public String getLicensePlate() {return licensePlate; }
    public void setLicensePlate(String licensePlate) {this.licensePlate = licensePlate; }
    public String getBrand() {return brand; }
    public void setBrand(String brand) {this.brand = brand; }
}
