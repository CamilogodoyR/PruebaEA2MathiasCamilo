package com.camilomathias.reservationservice.Service;

import com.camilomathias.reservationservice.Entity.Reservation;
import com.camilomathias.reservationservice.Repository.ReservationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ReservationService {

    private final ReservationRepository repository;

    public ReservationService(
            ReservationRepository repository
    ) {
        this.repository = repository;
    }

    public List<Reservation> findAll() {
        return repository.findAll();
    }

    public Reservation findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Reserva no encontrada"
                        ));
    }

    public Reservation create(
            Reservation reservation
    ) {

        reservation.setReservationDate(
                LocalDate.now()
        );

        reservation.setStatus("ACTIVE");

        return repository.save(reservation);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
