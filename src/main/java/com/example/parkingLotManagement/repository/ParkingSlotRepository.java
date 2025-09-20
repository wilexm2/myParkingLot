package com.example.parkingLotManagement.repository;

import com.example.parkingLotManagement.entity.ParkingSlot;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParkingSlotRepository extends JpaRepository<ParkingSlot, Long> {
    ParkingSlot findBySlotNumber(int slotNumber);
}


