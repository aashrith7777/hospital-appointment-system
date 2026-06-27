package com.aashrith.hospital_appointment_system.service;

import com.aashrith.hospital_appointment_system.dto.request.AppointmentRequest;
import com.aashrith.hospital_appointment_system.dto.request.RescheduleRequest;
import com.aashrith.hospital_appointment_system.dto.request.StatusUpdateRequest;
import com.aashrith.hospital_appointment_system.dto.response.AppointmentResponse;
import com.aashrith.hospital_appointment_system.dto.response.DashboardResponse;
import com.aashrith.hospital_appointment_system.dto.response.DoctorReportResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;

public interface AppointmentService {

    // ==========================
    // Appointment
    // ==========================

    AppointmentResponse bookAppointment(
            AppointmentRequest request
    );

    AppointmentResponse cancelAppointment(
            Long appointmentId
    );

    AppointmentResponse rescheduleAppointment(
            Long appointmentId,
            RescheduleRequest request
    );

    AppointmentResponse updateAppointmentStatus(
            Long appointmentId,
            StatusUpdateRequest request
    );

    // ==========================
    // Patient
    // ==========================

    List<AppointmentResponse> getAppointmentsByPatientEmail(
            String patientEmail
    );
    List<AppointmentResponse> getAppointmentsByDoctorAndDate(
        Long doctorId,
        LocalDate appointmentDate
);
    
    List<AppointmentResponse> getAppointmentHistory(
            String patientEmail
    );

    // ==========================
    // Admin
    // ==========================

    List<AppointmentResponse> getAllAppointments();

    Page<AppointmentResponse> getAllAppointments(
            Pageable pageable
    );

    Page<AppointmentResponse> getAppointmentsByDoctor(
            Long doctorId,
            Pageable pageable
    );

    Page<AppointmentResponse> getAppointmentsByDate(
            LocalDate appointmentDate,
            Pageable pageable
    );

    // ==========================
    // Dashboard
    // ==========================

    DashboardResponse getDashboard();

    // ==========================
    // Reports
    // ==========================

    List<DoctorReportResponse> doctorWiseReport();

    List<DoctorReportResponse> specializationWiseReport();

}