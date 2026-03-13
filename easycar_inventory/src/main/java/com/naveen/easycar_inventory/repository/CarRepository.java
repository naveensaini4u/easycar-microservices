package com.naveen.easycar_inventory.repository;

import com.naveen.easycar_inventory.entity.Car;
import com.naveen.easycar_inventory.enums.CarCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {
    List<Car> findByCategory(CarCategory category);

    List<Car> findByAvailableTrueAndUnderMaintenanceFalse();
}
