package com.naveen.easycar_reservation.service;

import com.naveen.easycar_reservation.client.InventoryClient;
import com.naveen.easycar_reservation.dto.CarDTO;
import com.naveen.easycar_reservation.dto.CreateReservationRequest;
import com.naveen.easycar_reservation.entity.Reservation;
import com.naveen.easycar_reservation.enums.ReservationStatus;
import com.naveen.easycar_reservation.repository.ReservationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservationService {

    private final ReservationRepository repository;
    private final InventoryClient inventoryClient;

    public ReservationService(
            ReservationRepository repository,
            InventoryClient inventoryClient) {
        this.repository = repository;
        this.inventoryClient = inventoryClient;
    }

    public Reservation createReservation(
            CreateReservationRequest request,
            String customerEmail) {

        if (request.getEndDate().isBefore(request.getStartDate())) {
            throw new RuntimeException("Invalid date range");
        }

        CarDTO car = inventoryClient.getCar(request.getCarId());

        if (!car.isAvailable()) {
            throw new RuntimeException("Car not available");
        }

        List<Reservation> existing =
                repository.findByCarIdAndStatus(
                        request.getCarId(),
                        ReservationStatus.ACTIVE
                );

        boolean overlap = existing.stream()
                .anyMatch(r ->
                        r.getStartDate().isBefore(request.getEndDate()) &&
                                r.getEndDate().isAfter(request.getStartDate())
                );

        if (overlap) {
            throw new RuntimeException(
                    "Car already booked for selected dates");
        }

        long days = request.getEndDate()
                .toEpochDay() - request.getStartDate().toEpochDay();

        double totalPrice = days * car.getDailyRate();

        Reservation reservation = new Reservation();
        reservation.setCarId(request.getCarId());
        reservation.setCustomerEmail(customerEmail);
        reservation.setStartDate(request.getStartDate());
        reservation.setEndDate(request.getEndDate());
        reservation.setTotalAmount(totalPrice);
        reservation.setStatus(ReservationStatus.ACTIVE);

        return repository.save(reservation);
    }
}
