package com.camilomathias.reservationservice.Controller;

import com.camilomathias.reservationservice.Entity.Reservation;
import com.camilomathias.reservationservice.Service.ReservationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservations")
public class ReservationController {

    private final ReservationService service;

    public ReservationController(
            ReservationService service
    ) {
        this.service = service;
    }

    @GetMapping
    public List<Reservation> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Reservation findById(
            @PathVariable Long id
    ) {
        return service.findById(id);
    }

    @PostMapping
    public Reservation create(
            @RequestBody Reservation reservation
    ) {
        return service.create(reservation);
    }

    @DeleteMapping("/{id}")
    public String delete(
            @PathVariable Long id
    ) {
        service.delete(id);

        return "Reserva eliminada";
    }
}
