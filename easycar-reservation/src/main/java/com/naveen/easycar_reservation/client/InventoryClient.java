package com.naveen.easycar_reservation.client;

import com.naveen.easycar_reservation.config.FeignConfig;
import com.naveen.easycar_reservation.dto.CarDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "easycar-inventory",configuration = FeignConfig.class)
public interface InventoryClient {

    @GetMapping("/api/v1/cars/{id}")
    CarDTO getCar(@PathVariable Long id);

    @PutMapping("/api/v1/cars/{id}/availability")
    void updateAvailability(
            @PathVariable Long id,
            @RequestParam boolean status
    );
}
