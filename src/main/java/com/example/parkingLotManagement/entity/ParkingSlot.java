package com.example.parkingLotManagement.entity;

import jakarta.persistence.*;

@Entity
public class ParkingSlot {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false, unique = true)
    private int slotNumber;

    @OneToOne(cascade = CascadeType.ALL)
    private Car car;

    // Getters and Setters
    public Long getId() { return id;
    }
    public void setId(Long id) { this.id = id;
    }
    public int getSlotNumber() { return slotNumber;
    }
    public void setSlotNumber(int slotNumber) { this.slotNumber = slotNumber;
    }
    public Car getCar() { return car;
    }
    public void setCar(Car car) { this.car = car;
    }
}
