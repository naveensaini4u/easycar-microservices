package com.naveen.easycar_reservation.service;

import com.naveen.easycar_reservation.client.InventoryClient;
import com.naveen.easycar_reservation.dto.CarDTO;
import com.naveen.easycar_reservation.dto.CreateReservationRequest;
import com.naveen.easycar_reservation.entity.Reservation;
import com.naveen.easycar_reservation.enums.ReservationStatus;
import com.naveen.easycar_reservation.repository.ReservationRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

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
            Long userId) {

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
        reservation.setUserId(userId);
        reservation.setCreatedAt(LocalDateTime.now());
        reservation.setStartDate(request.getStartDate());
        reservation.setEndDate(request.getEndDate());
        reservation.setTotalAmount(totalPrice);
        reservation.setStatus(ReservationStatus.ACTIVE);

        Reservation createdReservation = repository.save(reservation);
        inventoryClient.updateAvailability(request.getCarId(),false);
        return createdReservation;
    }

    public List<Reservation> getReservationsByEmail(Long userId){
        return repository.findByUserId(userId);
    }

    public Reservation cancelReservation(Long id, Long userId) {

        Reservation reservation = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Not found"));


        if (!reservation.getUserId().equals(userId)) {
            throw new RuntimeException("Not allowed");
        }


        if (reservation.getStartDate().isBefore(LocalDate.now())) {
            throw new RuntimeException("Cannot cancel started booking");
        }

        reservation.setStatus(ReservationStatus.CANCELLED);

        Reservation canceledReservation = repository.save(reservation);
        List<Reservation> active =
                repository.findByCarIdAndStatus(
                        reservation.getCarId(),
                        ReservationStatus.ACTIVE
                );

        if (active.isEmpty()) {
            inventoryClient.updateAvailability(reservation.getCarId(), true);
        }
        return canceledReservation;
    }

    public List<Reservation> getAllReservation(){
        return repository.findAll();
    }

    public List<Reservation> getReservationByCarByStatus(Long carId, ReservationStatus staus){
        return repository.findByCarIdAndStatus(
                carId,
                ReservationStatus.ACTIVE
        );
    }

    public Optional<Reservation> getReservationById(Long id){
        return repository.findById(id);
    }

    public Reservation updateReservation(Long id){
        Reservation reservation = getReservationById(id)
                .orElseThrow(() -> new RuntimeException("Not found"));

        reservation.setStatus(ReservationStatus.CANCELLED);

        Reservation updatedReservation = repository.save(reservation);
        List<Reservation> active =
                repository.findByCarIdAndStatus(
                        reservation.getCarId(),
                        ReservationStatus.ACTIVE
                );

        if (active.isEmpty()) {
            inventoryClient.updateAvailability(reservation.getCarId(), true);
        }
        return updatedReservation;
    }

    public List<Reservation> getUpcomingBookings(){
        LocalDate today = LocalDate.now();

        return repository.findUpcomingReservations(today);
    }
}
