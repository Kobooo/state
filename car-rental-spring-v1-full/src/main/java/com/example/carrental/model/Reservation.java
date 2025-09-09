
package com.example.carrental.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Reservation {
    private final String id;
    private final CarType carType;
    private final LocalDateTime start;
    private final LocalDateTime end; // exclusive
    private final String customer;

    public Reservation(String id, CarType carType, LocalDateTime start, LocalDateTime end, String customer) {
        this.id = id;
        this.carType = carType;
        this.start = start;
        this.end = end;
        this.customer = customer;
    }

    public static Reservation of(CarType type, LocalDateTime start, LocalDateTime end, String customer) {
        return new Reservation(UUID.randomUUID().toString(), type, start, end, customer);
    }

    public boolean overlaps(LocalDateTime otherStart, LocalDateTime otherEnd) {
        return start.isBefore(otherEnd) && otherStart.isBefore(end);
    }

    public String getId() { return id; }
    public CarType getCarType() { return carType; }
    public LocalDateTime getStart() { return start; }
    public LocalDateTime getEnd() { return end; }
    public String getCustomer() { return customer; }
}
