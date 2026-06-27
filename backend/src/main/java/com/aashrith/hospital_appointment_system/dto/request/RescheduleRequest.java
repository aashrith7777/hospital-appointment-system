package com.aashrith.hospital_appointment_system.dto.request;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RescheduleRequest {

    @NotNull(message = "Appointment date is required.")
    @FutureOrPresent(message = "Appointment cannot be in the past.")
    private LocalDate appointmentDate;

    @NotNull(message = "Start time is required.")
    private LocalTime startTime;

}