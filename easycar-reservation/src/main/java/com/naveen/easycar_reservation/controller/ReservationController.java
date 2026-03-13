package com.naveen.easycar_reservation.controller;

import com.naveen.easycar_reservation.dto.CreateReservationRequest;
import com.naveen.easycar_reservation.entity.Reservation;
import com.naveen.easycar_reservation.service.ReservationService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/reservations")
public class ReservationController {

    private final ReservationService service;

    public ReservationController(ReservationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Reservation> createReservation(
            @Valid @RequestBody CreateReservationRequest request,
            HttpServletRequest httpRequest
    ) {

        String email = httpRequest.getHeader("X-User-Email");

        Reservation reservation =
                service.createReservation(request, email);

        return ResponseEntity.ok(reservation);
    }
}
