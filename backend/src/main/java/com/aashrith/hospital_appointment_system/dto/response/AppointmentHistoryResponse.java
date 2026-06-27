package com.aashrith.hospital_appointment_system.dto.response;

import com.aashrith.hospital_appointment_system.enums.AppointmentStatus;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppointmentHistoryResponse {

    private Long id;

    private String doctorName;

    private String specialization;

    private LocalDate appointmentDate;

    private LocalTime startTime;

    private LocalTime endTime;

    private AppointmentStatus status;

    private String reason;

    private LocalDateTime createdAt;

}
