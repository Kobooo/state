
package com.example.carrental.dto;

import com.example.carrental.model.CarType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public class ReservationRequest {
    @NotNull
    private CarType carType;

    @NotNull
    private LocalDateTime start;

    @Min(1)
    private int days;

    private String customer;

    public CarType getCarType() { return carType; }
    public void setCarType(CarType carType) { this.carType = carType; }

    public LocalDateTime getStart() { return start; }
    public void setStart(LocalDateTime start) { this.start = start; }

    public int getDays() { return days; }
    public void setDays(int days) { this.days = days; }

    public String getCustomer() { return customer; }
    public void setCustomer(String customer) { this.customer = customer; }
}
