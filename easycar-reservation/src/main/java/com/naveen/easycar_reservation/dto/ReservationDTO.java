package com.naveen.easycar_reservation.dto;

import com.naveen.easycar_reservation.enums.ReservationStatus;

import java.time.LocalDate;

public class ReservationDTO {
    Long id;
    CarDTO car;
    UserDTO user;
    LocalDate startDate;
    LocalDate endDate;
    ReservationStatus status;
}
