package com.aashrith.hospital_appointment_system.service.impl;

import com.aashrith.hospital_appointment_system.dto.request.AppointmentRequest;
import com.aashrith.hospital_appointment_system.dto.request.RescheduleRequest;
import com.aashrith.hospital_appointment_system.entity.Appointment;
import com.aashrith.hospital_appointment_system.entity.Doctor;
import com.aashrith.hospital_appointment_system.enums.AppointmentStatus;
import com.aashrith.hospital_appointment_system.exception.InvalidSlotException;
import com.aashrith.hospital_appointment_system.exception.SlotAlreadyBookedException;
import com.aashrith.hospital_appointment_system.repository.AppointmentRepository;
import com.aashrith.hospital_appointment_system.service.AppointmentValidationService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentValidationServiceImpl
        implements AppointmentValidationService {

    private final AppointmentRepository appointmentRepository;

    // ==========================================================
    // BOOK APPOINTMENT
    // ==========================================================

    @Override
    public void validateAppointmentRequest(
            AppointmentRequest request,
            Doctor doctor
    ) {

        validateRequiredFields(request);

        validateDoctorAvailability(doctor);

        validatePastDate(request);

        validateWorkingHours(request, doctor);

        validateSlotAlignment(request, doctor);

        validateDoubleBooking(request, doctor);

    }

    // ==========================================================
    // RESCHEDULE
    // ==========================================================

    @Override
    public void validateRescheduleRequest(

            Appointment appointment,

            RescheduleRequest request,

            Doctor doctor

    ) {

        if (appointment == null) {

            throw new InvalidSlotException(
                    "Appointment not found."
            );

        }

        if (request == null) {

            throw new InvalidSlotException(
                    "Reschedule request is required."
            );

        }

        validateDoctorAvailability(doctor);

        LocalDateTime requestedDateTime =
                LocalDateTime.of(

                        request.getAppointmentDate(),

                        request.getStartTime()

                );

        if (requestedDateTime.isBefore(LocalDateTime.now())) {

            throw new InvalidSlotException(

                    "Cannot reschedule to a past date."

            );

        }

        LocalTime endTime =

                request.getStartTime()

                        .plusMinutes(

                                doctor.getSlotMinutes()

                        );

        if (

                request.getStartTime().isBefore(

                        doctor.getWorkStart()

                )

        ) {

            throw new InvalidSlotException(

                    "Slot is before doctor's working hours."

            );

        }

        if (

                endTime.isAfter(

                        doctor.getWorkEnd()

                )

        ) {

            throw new InvalidSlotException(

                    "Slot exceeds doctor's working hours."

            );

        }
                long difference =

                Duration.between(

                        doctor.getWorkStart(),

                        request.getStartTime()

                ).toMinutes();

        if (difference % doctor.getSlotMinutes() != 0) {

            throw new InvalidSlotException(

                    "Selected slot does not align with doctor's slot duration."

            );

        }

        boolean alreadyBooked =

                appointmentRepository

                        .existsByDoctorAndAppointmentDateAndStartTimeAndStatusIn(

                                doctor,

                                request.getAppointmentDate(),

                                request.getStartTime(),

                                List.of(

                                        AppointmentStatus.BOOKED

                                )

                        );

        if (

                alreadyBooked &&

                !(

                        appointment.getAppointmentDate().equals(

                                request.getAppointmentDate()

                        )

                        &&

                        appointment.getStartTime().equals(

                                request.getStartTime()

                        )

                )

        ) {

            throw new SlotAlreadyBookedException(

                    "Selected slot has already been booked."

            );

        }

    }

    // ==========================================================
    // PAGINATION
    // ==========================================================

    @Override
    public void validatePagination(
            Pageable pageable
    ) {

        if (pageable == null) {

            throw new IllegalArgumentException(

                    "Pagination information is required."

            );

        }

        if (pageable.getPageNumber() < 0) {

            throw new IllegalArgumentException(

                    "Page number cannot be negative."

            );

        }

        if (pageable.getPageSize() <= 0) {

            throw new IllegalArgumentException(

                    "Page size must be greater than zero."

            );

        }

        if (pageable.getPageSize() > 100) {

            throw new IllegalArgumentException(

                    "Maximum page size is 100."

            );

        }

    }

    // ==========================================================
    // SEARCH
    // ==========================================================

    @Override
    public void validateSearchKeyword(
            String keyword
    ) {

        if (

                keyword == null ||

                keyword.isBlank()

        ) {

            throw new IllegalArgumentException(

                    "Search keyword cannot be empty."

            );

        }

    }

    // ==========================================================
    // DOCTOR
    // ==========================================================

    @Override
    public void validateDoctorAvailability(
            Doctor doctor
    ) {

        if (doctor == null) {

            throw new InvalidSlotException(

                    "Doctor not found."

            );

        }

        if (!Boolean.TRUE.equals(doctor.getActive())) {

            throw new InvalidSlotException(

                    "Doctor is currently inactive."

            );

        }

    }
        // ==========================================================
    // PRIVATE HELPERS
    // ==========================================================

    private void validateRequiredFields(
            AppointmentRequest request
    ) {

        if (request == null) {

            throw new InvalidSlotException(
                    "Appointment request is required."
            );

        }

        if (request.getAppointmentDate() == null) {

            throw new InvalidSlotException(
                    "Appointment date is required."
            );

        }

        if (request.getStartTime() == null) {

            throw new InvalidSlotException(
                    "Appointment start time is required."
            );

        }

    }

    private void validatePastDate(
            AppointmentRequest request
    ) {

        LocalDateTime appointmentDateTime =

                LocalDateTime.of(

                        request.getAppointmentDate(),

                        request.getStartTime()

                );

        if (appointmentDateTime.isBefore(LocalDateTime.now())) {

            throw new InvalidSlotException(

                    "Appointments cannot be booked in the past."

            );

        }

    }

    private void validateWorkingHours(

            AppointmentRequest request,

            Doctor doctor

    ) {

        LocalTime endTime =

                request.getStartTime()

                        .plusMinutes(

                                doctor.getSlotMinutes()

                        );

        if (

                request.getStartTime().isBefore(

                        doctor.getWorkStart()

                )

        ) {

            throw new InvalidSlotException(

                    "Selected slot starts before doctor's working hours."

            );

        }

        if (

                endTime.isAfter(

                        doctor.getWorkEnd()

                )

        ) {

            throw new InvalidSlotException(

                    "Selected slot exceeds doctor's working hours."

            );

        }

    }

    private void validateSlotAlignment(

            AppointmentRequest request,

            Doctor doctor

    ) {

        long difference =

                Duration.between(

                        doctor.getWorkStart(),

                        request.getStartTime()

                ).toMinutes();

        if (difference < 0) {

            throw new InvalidSlotException(

                    "Invalid appointment time."

            );

        }

        if (difference % doctor.getSlotMinutes() != 0) {

            throw new InvalidSlotException(

                    "Selected slot does not align with doctor's slot duration."

            );

        }

    }

    private void validateDoubleBooking(

            AppointmentRequest request,

            Doctor doctor

    ) {

        boolean alreadyBooked =

                appointmentRepository

                        .existsByDoctorAndAppointmentDateAndStartTimeAndStatusIn(

                                doctor,

                                request.getAppointmentDate(),

                                request.getStartTime(),

                                List.of(

                                        AppointmentStatus.BOOKED

                                )

                        );

        if (alreadyBooked) {

            throw new SlotAlreadyBookedException(

                    "The selected appointment slot has already been booked."

            );

        }

    }

}


