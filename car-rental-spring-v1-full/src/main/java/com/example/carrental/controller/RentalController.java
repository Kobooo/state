
package com.example.carrental.controller;

import com.example.carrental.dto.ReservationRequest;
import com.example.carrental.model.CarType;
import com.example.carrental.model.Reservation;
import com.example.carrental.service.RentalService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class RentalController {

    private final RentalService service;

    public RentalController(RentalService service) {
        this.service = service;
    }

    @GetMapping("/availability")
    public int availability(
            @RequestParam("type") CarType type,
            @RequestParam("start") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam("days") int days) {
        return service.available(type, start, days);
    }

    @PostMapping("/reservations")
    public Reservation create(@Valid @RequestBody ReservationRequest req) {
        return service.reserve(req.getCarType(), req.getStart(), req.getDays(), req.getCustomer());
    }

    @DeleteMapping("/reservations/{id}")
    public ResponseEntity<Void> cancel(@PathVariable String id) {
        return service.cancel(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @GetMapping("/reservations")
    public List<Reservation> list(@RequestParam(value = "type", required = false) CarType type) {
        return service.list(type);
    }
}
