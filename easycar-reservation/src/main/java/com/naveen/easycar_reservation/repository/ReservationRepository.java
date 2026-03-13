package com.naveen.easycar_reservation.repository;

import com.naveen.easycar_reservation.entity.Reservation;
import com.naveen.easycar_reservation.enums.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservationRepository
        extends JpaRepository<Reservation, Long> {

    List<Reservation> findByCarIdAndStatus(
            Long carId,
            ReservationStatus status
    );

    List<Reservation> findByCustomerEmail(String email);
}
