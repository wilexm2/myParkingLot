package com.example.parkingLotManagement.service;

import com.example.parkingLotManagement.entity.Car;
import com.example.parkingLotManagement.entity.ParkingSlot;
import com.example.parkingLotManagement.repository.CarRepository;
import com.example.parkingLotManagement.repository.ParkingSlotRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ParkingLotService {

    private final ParkingSlotRepository parkingSlotRepository;
    private final CarRepository carRepository;

    public ParkingLotService(ParkingSlotRepository parkingSlotRepository, CarRepository carRepository) {
        this.parkingSlotRepository = parkingSlotRepository;
        this.carRepository = carRepository;
    }

    public String parkCar(int slotNumber, Car car) {
        ParkingSlot slot = parkingSlotRepository.findBySlotNumber(slotNumber);

        if (slot == null) {
            slot = new ParkingSlot();
            slot.setSlotNumber(slotNumber);
        }
        Optional<Car> existingCar = carRepository.findByLicensePlate(car.getLicensePlate());
        if (existingCar.isPresent()) {
            throw new IllegalArgumentException("Car with plate " + car.getLicensePlate() + " is already parked!");
        }

        if (slot.getCar() != null) {
            return "Slot already occupied!";
        }

        Car savedCar = carRepository.save(car);
        slot.setCar(savedCar);
        parkingSlotRepository.save(slot);

        return "Car parked at slot " + slotNumber;
    }

    public String removeCar(int slotNumber) {
        ParkingSlot slot = parkingSlotRepository.findBySlotNumber(slotNumber);
        if (slot == null || slot.getCar() == null) {
            return "Slot is already empty!";
        }

        slot.setCar(null);
        parkingSlotRepository.save(slot);
        return "Car removed from slot " + slotNumber;
    }

    public String updateCarInSlot(int slotNumber, Car car) {
        ParkingSlot slot = parkingSlotRepository.findBySlotNumber(slotNumber);
        if (slot == null) {
            return "Slot does not exist!";
        }

        Car savedCar = carRepository.save(car);
        slot.setCar(savedCar);
        parkingSlotRepository.save(slot);
        return "Car updated in slot " + slotNumber;
    }


    public List<ParkingSlot> getAllSlots() {
        return parkingSlotRepository.findAll();
    }

    public List<ParkingSlot> getOccupiedSlots() {
        return parkingSlotRepository.findAll()
                .stream()
                .filter(slot -> slot.getCar() != null)
                .collect(Collectors.toList());
    }

    public List<ParkingSlot> getEmptySlots() {
        return parkingSlotRepository.findAll()
                .stream()
                .filter(slot -> slot.getCar() == null)
                .collect(Collectors.toList());
    }

    public Car getCarById(Long carId) {
        return carRepository.findById(carId).orElse(null);
    }

    public ParkingSlot getSlotById(Long slotId) {
        return parkingSlotRepository.findById(slotId).orElse(null);
    }
}
