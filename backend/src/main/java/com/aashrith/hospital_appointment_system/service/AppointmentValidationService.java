package com.aashrith.hospital_appointment_system.service;

import com.aashrith.hospital_appointment_system.dto.request.AppointmentRequest;
import com.aashrith.hospital_appointment_system.dto.request.RescheduleRequest;
import com.aashrith.hospital_appointment_system.entity.Appointment;
import com.aashrith.hospital_appointment_system.entity.Doctor;
import org.springframework.data.domain.Pageable;

public interface AppointmentValidationService {

    // ==========================================
    // Appointment Booking
    // ==========================================

    void validateAppointmentRequest(
            AppointmentRequest request,
            Doctor doctor
    );

    // ==========================================
    // Reschedule
    // ==========================================

    void validateRescheduleRequest(
            Appointment appointment,
            RescheduleRequest request,
            Doctor doctor
    );

    // ==========================================
    // Pagination
    // ==========================================

    void validatePagination(
            Pageable pageable
    );

    // ==========================================
    // Search
    // ==========================================

    void validateSearchKeyword(
            String keyword
    );

    // ==========================================
    // Doctor
    // ==========================================

    void validateDoctorAvailability(
            Doctor doctor
    );

}