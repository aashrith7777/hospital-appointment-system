package com.aashrith.hospital_appointment_system.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppointmentRequest {

    @NotNull
    private Long doctorId;

    @NotBlank
    private String patientName;

    @Email
    @NotBlank
    private String patientEmail;

    @NotBlank
    private String patientPhone;

    @NotBlank
    private String reason;

    @NotNull
    private LocalDate appointmentDate;

    @NotNull
    private LocalTime startTime;

}