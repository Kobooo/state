
package com.example.carrental.service;

import com.example.carrental.model.CarType;
import com.example.carrental.model.Reservation;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

@Service
public class RentalService {

    private final Map<CarType, Integer> inventory = new EnumMap<>(CarType.class);
    private final List<Reservation> reservations = new CopyOnWriteArrayList<>();

    public RentalService() {
        // default fleet sizes; adjust as needed
        inventory.put(CarType.SEDAN, 2);
        inventory.put(CarType.SUV, 1);
        inventory.put(CarType.VAN, 1);
    }

    public Map<CarType, Integer> getInventory() {
        return Collections.unmodifiableMap(inventory);
    }

    private LocalDateTime end(LocalDateTime start, int days) {
        if (days <= 0) throw new IllegalArgumentException("days must be positive");
        return start.plusDays(days);
    }

    public int available(CarType type, LocalDateTime start, int days) {
        LocalDateTime end = end(start, days);
        int total = inventory.getOrDefault(type, 0);
        long inUse = reservations.stream()
                .filter(r -> r.getCarType() == type && r.overlaps(start, end))
                .count();
        return Math.max(total - (int) inUse, 0);
    }

    public boolean canReserve(CarType type, LocalDateTime start, int days) {
        return available(type, start, days) > 0;
    }

    public Reservation reserve(CarType type, LocalDateTime start, int days, String customer) {
        if (!inventory.containsKey(type)) throw new IllegalArgumentException("Unsupported car type: " + type);
        LocalDateTime end = end(start, days);
        if (available(type, start, days) <= 0) throw new IllegalStateException("No cars available for the requested interval");
        Reservation res = Reservation.of(type, start, end, customer);
        reservations.add(res);
        return res;
    }

    public boolean cancel(String reservationId) {
        return reservations.removeIf(r -> r.getId().equals(reservationId));
    }

    public List<Reservation> list(CarType type) {
        return reservations.stream()
                .filter(r -> type == null || r.getCarType() == type)
                .collect(Collectors.toList());
    }
}
