package com.aashrith.hospital_appointment_system.dto.response;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashboardResponse {

    // =========================
    // Summary Cards
    // =========================

    private long totalDoctors;

    private long activeDoctors;

    private long totalPatients;

    private long totalAppointments;

    private long bookedAppointments;

    private long completedAppointments;

    private long cancelledAppointments;

    private long noShowAppointments;

    private long todayAppointments;

    private long upcomingAppointments;

    // =========================
    // Dashboard Charts
    // =========================

    private List<StatisticsResponse> appointmentStatusChart;

    private List<StatisticsResponse> specializationChart;

    private List<StatisticsResponse> doctorChart;

}