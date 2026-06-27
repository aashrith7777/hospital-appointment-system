package com.aashrith.hospital_appointment_system.dto.response;

import com.aashrith.hospital_appointment_system.enums.AppointmentStatus;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppointmentResponse {

    private Long id;

    private String doctorName;

    private String specialization;

    private String patientName;

    private String patientEmail;

    private String patientPhone;

    private String reason;

    private LocalDate appointmentDate;

    private LocalTime startTime;

    private LocalTime endTime;

    private AppointmentStatus status;

}