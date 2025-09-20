package com.example.parkingLotManagement.controller;

import com.example.parkingLotManagement.entity.Car;
import com.example.parkingLotManagement.entity.ParkingSlot;
import com.example.parkingLotManagement.service.ParkingLotService;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/parking-lot")
public class ParkingLotController {

    private final ParkingLotService parkingLotService;

    public ParkingLotController(ParkingLotService parkingLotService) {
        this.parkingLotService = parkingLotService;
    }

    @PostMapping("/park")
    public String parkCar(@RequestParam int slotNumber, @RequestBody Car car) {
        return parkingLotService.parkCar(slotNumber, car);
    }

    @DeleteMapping("/remove/{slotNumber}")
    public String removeCar(@PathVariable int slotNumber) {
        return parkingLotService.removeCar(slotNumber);
    }

    @PutMapping("/update/{slotNumber}")
    public String updateCarInSlot(@PathVariable int slotNumber, @RequestBody Car car) {
        return parkingLotService.updateCarInSlot(slotNumber, car);
    }

    @GetMapping("/slots")
    public List<ParkingSlot> getAllSlots() {
        return parkingLotService.getAllSlots();
    }

    @GetMapping("/slots/occupied")
    public List<ParkingSlot> getOccupiedSlots() {
        return parkingLotService.getOccupiedSlots();
    }

    @GetMapping("/slots/empty")
    public List<ParkingSlot> getEmptySlots() {
        return parkingLotService.getEmptySlots();
    }

    @GetMapping("/cars/{id}")
    public Car getCarById(@PathVariable Long id) {
        return parkingLotService.getCarById(id);
    }

    @GetMapping("/slots/{id}")
    public ParkingSlot getSlotById(@PathVariable Long id) {
        return parkingLotService.getSlotById(id);
    }
}
