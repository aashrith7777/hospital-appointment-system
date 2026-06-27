package com.aashrith.hospital_appointment_system.service.impl;

import com.aashrith.hospital_appointment_system.dto.response.DashboardResponse;
import com.aashrith.hospital_appointment_system.dto.response.StatisticsResponse;
import com.aashrith.hospital_appointment_system.entity.Doctor;
import com.aashrith.hospital_appointment_system.enums.AppointmentStatus;
import com.aashrith.hospital_appointment_system.repository.AppointmentRepository;
import com.aashrith.hospital_appointment_system.repository.DoctorRepository;
import com.aashrith.hospital_appointment_system.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DashboardServiceImpl implements DashboardService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;

    @Override
    public DashboardResponse getDashboard() {

        DashboardResponse response = DashboardResponse.builder()

                .totalDoctors(
                        doctorRepository.count()
                )

                .activeDoctors(
                        doctorRepository.countByActiveTrue()
                )

                .totalAppointments(
                        appointmentRepository.count()
                )

                .bookedAppointments(
                        appointmentRepository.countByStatus(
                                AppointmentStatus.BOOKED
                        )
                )

                .completedAppointments(
                        appointmentRepository.countByStatus(
                                AppointmentStatus.COMPLETED
                        )
                )

                .cancelledAppointments(
                        appointmentRepository.countByStatus(
                                AppointmentStatus.CANCELLED
                        )
                )

                .noShowAppointments(
                        appointmentRepository.countByStatus(
                                AppointmentStatus.NO_SHOW
                        )
                )

                .todayAppointments(
                        appointmentRepository.countByAppointmentDate(
                                LocalDate.now()
                        )
                )

                .upcomingAppointments(
                        appointmentRepository.countByAppointmentDateGreaterThanEqual(
                                LocalDate.now().plusDays(1)
                        )
                )

                .totalPatients(
                        countDistinctPatients()
                )

                .appointmentStatusChart(
                        appointmentStatusChart()
                )

                .specializationChart(
                        specializationChart()
                )

                .doctorChart(
                        doctorChart()
                )

                .build();

        return response;

    }
        // =====================================================
    // PRIVATE METHODS
    // =====================================================

    private long countDistinctPatients() {

        return appointmentRepository

                .findAll()

                .stream()

                .map(appointment ->

                        appointment.getPatientEmail()

                                .trim()

                                .toLowerCase()

                )

                .distinct()

                .count();

    }

    private List<StatisticsResponse> appointmentStatusChart() {

        return appointmentRepository

                .appointmentStatusStatistics()

                .stream()

                .map(row -> {

                    long total = appointmentRepository.count();

                    long value = ((Number) row[1]).longValue();

                    double percentage =
                            total == 0
                                    ? 0.0
                                    : (value * 100.0) / total;

                    return StatisticsResponse.builder()

                            .label(
                                    row[0].toString()
                            )

                            .value(
                                    value
                            )

                            .percentage(
                                    percentage
                            )

                            .build();

                })

                .toList();

    }

    private List<StatisticsResponse> specializationChart() {

        return appointmentRepository

                .specializationStatistics()

                .stream()

                .map(row -> {

                    long total = appointmentRepository.count();

                    long value = ((Number) row[1]).longValue();

                    double percentage =
                            total == 0
                                    ? 0.0
                                    : (value * 100.0) / total;

                    return StatisticsResponse.builder()

                            .label(
                                    row[0].toString()
                            )

                            .value(
                                    value
                            )

                            .percentage(
                                    percentage
                            )

                            .build();

                })

                .toList();

    }
        private List<StatisticsResponse> doctorChart() {

        return appointmentRepository

                .doctorStatistics()

                .stream()

                .map(row -> {

                    long total = appointmentRepository.count();

                    long value = ((Number) row[1]).longValue();

                    double percentage =
                            total == 0
                                    ? 0.0
                                    : (value * 100.0) / total;

                    return StatisticsResponse.builder()

                            .label(
                                    row[0].toString()
                            )

                            .value(
                                    value
                            )

                            .percentage(
                                    percentage
                            )

                            .build();

                })

                .toList();

    }

}