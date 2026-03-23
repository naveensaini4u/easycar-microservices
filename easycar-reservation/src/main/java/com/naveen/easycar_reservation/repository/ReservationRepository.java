package com.naveen.easycar_reservation.repository;

import com.naveen.easycar_reservation.entity.Reservation;
import com.naveen.easycar_reservation.enums.ReservationStatus;
import feign.Param;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepository
        extends JpaRepository<Reservation, Long> {

    List<Reservation> findByCarIdAndStatus(
            Long carId,
            ReservationStatus status
    );

    List<Reservation> findByUserId(Long id);

    @Query("SELECT b FROM Reservation b WHERE b.startDate >= :today AND b.status = 'ACTIVE'")
    List<Reservation> findUpcomingReservations(@Param("today") LocalDate today);
}
