package com.naveen.easycar_inventory.controller;

import com.naveen.easycar_inventory.entity.Car;
import com.naveen.easycar_inventory.enums.RoleName;
import com.naveen.easycar_inventory.service.CarService;
import com.naveen.easycar_inventory.utils.RequireRole;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/cars")
public class CarController {

    private final CarService service;

    public CarController(CarService service) {
        this.service = service;
    }

    @RequireRole({RoleName.ROLE_ADMIN, RoleName.ROLE_STAFF})
    @PostMapping
    public ResponseEntity<Car> addCar(@RequestBody Car car, HttpServletRequest request) {
        return ResponseEntity.ok(service.addCar(car));
    }

    @RequireRole({RoleName.ROLE_ADMIN})
    @GetMapping
    public ResponseEntity<List<Car>> getAllCar() {
        return ResponseEntity.ok(service.getAllCars());
    }

    @GetMapping("/available")
    public ResponseEntity<List<Car>> availableCars() {
        return ResponseEntity.ok(service.getAllAvailableCars());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<Car>> getCarAvailability(
            @PathVariable Long id,
            HttpServletRequest request
    ) {

        return ResponseEntity.ok(
                service.getCar(id)
        );
    }

    @RequireRole({RoleName.ROLE_ADMIN, RoleName.ROLE_STAFF})
    @PutMapping("/{id}/availability")
    public ResponseEntity<Car> updateAvailability(
            @PathVariable Long id,
            @RequestParam boolean status,
            HttpServletRequest request
    ) {

        return ResponseEntity.ok(
                service.updateAvailability(id, status)
        );
    }

    @RequireRole(RoleName.ROLE_ADMIN)
    @PutMapping("/{id}/rate")
    public ResponseEntity<Car> updateRate(
            @PathVariable Long id,
            @RequestParam double rate,
            HttpServletRequest request
    ) {

        return ResponseEntity.ok(
                service.updateRate(id, rate)
        );
    }
}
