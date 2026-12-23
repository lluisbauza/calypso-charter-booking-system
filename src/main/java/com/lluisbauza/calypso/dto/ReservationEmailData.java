package com.lluisbauza.calypso.dto;

import com.lluisbauza.calypso.enums.ReservationStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public record ReservationEmailData(
        String clientName,
        String reservationCode,
        LocalDate date,
        LocalTime departureTime,
        Integer pax,
        ReservationStatus status,
        BigDecimal price
) {
}
