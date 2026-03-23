package com.naveen.easycar_inventory.service;

import com.naveen.easycar_inventory.entity.Car;
import com.naveen.easycar_inventory.repository.CarRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CarService {

    private final CarRepository repository;

    public CarService(CarRepository repository) {
        this.repository = repository;
    }

    public Car addCar(Car car) {
        return repository.save(car);
    }

    public List<Car> getAllCars() {
        return repository
                .findAll();
    }

    public List<Car> getAllAvailableCars() {
        return repository
                .findByAvailableTrueAndUnderMaintenanceFalse();
    }

    public Optional<Car> getCar(Long id) {
        return repository.findById(id);
    }

    public Car updateAvailability(Long id, boolean status) {
        Car car = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Car not found")
                );

        car.setAvailable(status);
        return repository.save(car);
    }

    public Car updateRate(Long id, double rate) {
        Car car = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Car not found")
                );

        car.setDailyRate(rate);
        return repository.save(car);
    }
}
