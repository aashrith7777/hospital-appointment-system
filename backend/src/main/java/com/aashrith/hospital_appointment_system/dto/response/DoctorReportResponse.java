package com.aashrith.hospital_appointment_system.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoctorReportResponse {

    private Long doctorId;

    private String doctorName;

    private String specialization;

    private String hospitalName;

    private long totalAppointments;

    private long bookedAppointments;

    private long completedAppointments;

    private long cancelledAppointments;

    private long noShowAppointments;

}