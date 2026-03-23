package com.naveen.easycar_reservation.controller;

import com.naveen.easycar_reservation.dto.CreateReservationRequest;
import com.naveen.easycar_reservation.entity.Reservation;
import com.naveen.easycar_reservation.enums.ReservationStatus;
import com.naveen.easycar_reservation.enums.RoleName;
import com.naveen.easycar_reservation.service.ReservationService;
import com.naveen.easycar_reservation.utils.RequireRole;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/reservations")
public class ReservationController {

    private final ReservationService service;

    public ReservationController(ReservationService service) {
        this.service = service;
    }

    @PostMapping("/add")
    @RequireRole({RoleName.ROLE_ADMIN,RoleName.ROLE_CUSTOMER,RoleName.ROLE_STAFF})
    public ResponseEntity<Reservation> createReservation(
            @Valid @RequestBody CreateReservationRequest request,
            HttpServletRequest httpRequest
    ) {
        Long userId = Long.parseLong(httpRequest.getHeader("X-User-Id"));
        System.out.println("REQUEST RESERVATION===>"+userId.toString());
        Reservation reservation =
                service.createReservation(request, userId);

        return ResponseEntity.ok(reservation);
    }

    @RequireRole({
            RoleName.ROLE_CUSTOMER,
            RoleName.ROLE_ADMIN,
            RoleName.ROLE_STAFF
    })
    @GetMapping("/my")
    public ResponseEntity<List<Reservation>> getMyReservation(HttpServletRequest request){

        Long userId = Long.parseLong(request.getHeader("X-User-Id"));

        return ResponseEntity.ok(
                service.getReservationsByEmail(userId)
        );
    }

    @RequireRole({
            RoleName.ROLE_CUSTOMER,
            RoleName.ROLE_ADMIN
    })
    @PutMapping("/{id}/cancel")
    public ResponseEntity<Reservation> cancelReservation(
            @PathVariable Long id,
            HttpServletRequest request
    ) {

        Long userId = Long.parseLong(request.getHeader("X-User-Id"));

        return ResponseEntity.ok(
                service.cancelReservation(id, userId)
        );
    }

    @RequireRole({
            RoleName.ROLE_ADMIN,
            RoleName.ROLE_STAFF
    })
    @GetMapping
    public ResponseEntity<List<Reservation>> getAll() {
        return ResponseEntity.ok(service.getAllReservation());
    }

    @RequireRole({
            RoleName.ROLE_ADMIN,
            RoleName.ROLE_STAFF
    })
    @GetMapping("/car/{carId}")
    public ResponseEntity<List<Reservation>> getByCar(
            @PathVariable Long carId
    ) {
        return ResponseEntity.ok(
                service.getReservationByCarByStatus(
                        carId,
                        ReservationStatus.ACTIVE
                )
        );
    }

    @RequireRole(RoleName.ROLE_ADMIN)
    @PutMapping("/{id}/override")
    public ResponseEntity<Reservation> overrideReservation(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(service.updateReservation(id));
    }

    @RequireRole({RoleName.ROLE_STAFF,RoleName.ROLE_ADMIN})
    @GetMapping("/staff/upcomingBookings")
    public ResponseEntity<List<Reservation>> getUpcomingBookings() {

        return ResponseEntity.ok(service.getUpcomingBookings());
    }
}
