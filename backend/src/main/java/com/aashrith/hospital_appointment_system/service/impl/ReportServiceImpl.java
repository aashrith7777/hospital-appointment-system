package com.aashrith.hospital_appointment_system.service.impl;

import com.aashrith.hospital_appointment_system.dto.response.DoctorReportResponse;
import com.aashrith.hospital_appointment_system.dto.response.ReportSummaryResponse;
import com.aashrith.hospital_appointment_system.entity.Doctor;
import com.aashrith.hospital_appointment_system.enums.AppointmentStatus;
import com.aashrith.hospital_appointment_system.repository.AppointmentRepository;
import com.aashrith.hospital_appointment_system.repository.DoctorRepository;
import com.aashrith.hospital_appointment_system.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReportServiceImpl implements ReportService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;

    @Override
    public ReportSummaryResponse getSummary() {

        return ReportSummaryResponse.builder()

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

                .totalDoctors(
                        doctorRepository.count()
                )

                .activeDoctors(
                        doctorRepository.countByActiveTrue()
                )

                .totalPatients(
                        appointmentRepository.findAll()
                                .stream()
                                .map(a -> a.getPatientEmail().toLowerCase())
                                .distinct()
                                .count()
                )

                .build();

    }

    @Override
    public List<DoctorReportResponse> doctorReport() {

        return doctorRepository

                .findByActiveTrueOrderByNameAsc()

                .stream()

                .map(this::mapDoctorReport)

                .toList();

    }

    private DoctorReportResponse mapDoctorReport(
            Doctor doctor
    ) {

        return DoctorReportResponse.builder()

                .doctorId(
                        doctor.getId()
                )

                .doctorName(
                        doctor.getName()
                )

                .specialization(
                        doctor.getSpecialization().name()
                )

                .hospitalName(
                        doctor.getHospitalName()
                )

                .totalAppointments(
                        appointmentRepository.totalAppointmentsOfDoctor(
                                doctor.getId()
                        )
                )

                .bookedAppointments(
                        appointmentRepository.totalAppointmentsOfDoctorByStatus(
                                doctor.getId(),
                                AppointmentStatus.BOOKED
                        )
                )

                .completedAppointments(
                        appointmentRepository.totalAppointmentsOfDoctorByStatus(
                                doctor.getId(),
                                AppointmentStatus.COMPLETED
                        )
                )

                .cancelledAppointments(
                        appointmentRepository.totalAppointmentsOfDoctorByStatus(
                                doctor.getId(),
                                AppointmentStatus.CANCELLED
                        )
                )

                .noShowAppointments(
                        appointmentRepository.totalAppointmentsOfDoctorByStatus(
                                doctor.getId(),
                                AppointmentStatus.NO_SHOW
                        )
                )

                .build();

    }

}