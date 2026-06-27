package com.aashrith.hospital_appointment_system.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReportSummaryResponse {

    private long totalAppointments;

    private long bookedAppointments;

    private long completedAppointments;

    private long cancelledAppointments;

    private long noShowAppointments;

    private long totalDoctors;

    private long activeDoctors;

    private long totalPatients;

}