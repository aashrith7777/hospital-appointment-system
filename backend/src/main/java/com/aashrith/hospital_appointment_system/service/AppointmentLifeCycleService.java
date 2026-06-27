package com.aashrith.hospital_appointment_system.service;

import com.aashrith.hospital_appointment_system.entity.Appointment;
import com.aashrith.hospital_appointment_system.enums.AppointmentStatus;

public interface AppointmentLifeCycleService {

    // ==========================================
    // Status Transition
    // ==========================================

    void validateStatusTransition(
            Appointment appointment,
            AppointmentStatus newStatus
    );

    // ==========================================
    // Reschedule
    // ==========================================

    void validateReschedule(
            Appointment appointment
    );

    // ==========================================
    // Cancellation
    // ==========================================

    void validateCancellation(
            Appointment appointment
    );

    // ==========================================
    // Completion
    // ==========================================

    void validateCompletion(
            Appointment appointment
    );

    // ==========================================
    // No Show
    // ==========================================

    void validateNoShow(
            Appointment appointment
    );

    // ==========================================
    // History
    // ==========================================

    boolean isHistoryAppointment(
            Appointment appointment
    );

}