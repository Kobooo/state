
package com.example.carrental;

import com.example.carrental.model.CarType;
import com.example.carrental.model.Reservation;
import com.example.carrental.service.RentalService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class RentalServiceTest {

    private RentalService service;
    private LocalDateTime start;

    @BeforeEach
    void setup() {
        service = new RentalService();
        start = LocalDateTime.of(2025,1,1,10,0,0);
    }

    @Test
    void successfulReservation() {
        assertTrue(service.canReserve(CarType.SEDAN, start, 3));
        Reservation r = service.reserve(CarType.SEDAN, start, 3, "Alice");
        assertNotNull(r.getId());
        assertEquals(1, service.available(CarType.SEDAN, start, 3));
    }

    @Test
    void overlappingLimitsCapacity() {
        service.reserve(CarType.SEDAN, start, 2, null);
        service.reserve(CarType.SEDAN, start.plusHours(1), 1, null);
        assertThrows(IllegalStateException.class, () -> service.reserve(CarType.SEDAN, start.plusHours(2), 1, null));
    }

    @Test
    void backToBackAllowed() {
        service.reserve(CarType.SUV, start, 2, null);
        LocalDateTime later = start.plusDays(2);
        assertTrue(service.canReserve(CarType.SUV, later, 1));
    }

    @Test
    void differentTypesIndependent() {
        service.reserve(CarType.VAN, start, 1, null);
        assertDoesNotThrow(() -> service.reserve(CarType.SUV, start, 1, null));
    }

    @Test
    void cancelRestoresCapacity() {
        Reservation r = service.reserve(CarType.SEDAN, start, 1, null);
        assertEquals(1, service.available(CarType.SEDAN, start, 1));
        assertTrue(service.cancel(r.getId()));
        assertEquals(2, service.available(CarType.SEDAN, start, 1));
    }

    @Test
    void invalidDays() {
        assertThrows(IllegalArgumentException.class, () -> service.reserve(CarType.SEDAN, start, 0, null));
    }
}
