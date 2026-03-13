package com.naveen.easycar_reservation.client;

import com.naveen.easycar_reservation.dto.CarDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "easycar-inventory")
public interface InventoryClient {

    @GetMapping("/api/cars/{id}")
    CarDTO getCar(@PathVariable Long id);
}
