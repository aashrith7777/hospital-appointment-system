package com.aashrith.hospital_appointment_system.service.impl;

import com.aashrith.hospital_appointment_system.entity.Appointment;
import com.aashrith.hospital_appointment_system.enums.AppointmentStatus;
import com.aashrith.hospital_appointment_system.exception.InvalidStatusTransitionException;
import com.aashrith.hospital_appointment_system.service.AppointmentLifeCycleService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;

@Service
public class AppointmentLifeCycleServiceImpl
        implements AppointmentLifeCycleService {

    @Override
    public void validateStatusTransition(

            Appointment appointment,

            AppointmentStatus newStatus

    ) {

        if (appointment == null) {

            throw new InvalidStatusTransitionException(
                    "Appointment does not exist."
            );

        }

        if (newStatus == null) {

            throw new InvalidStatusTransitionException(
                    "Appointment status is required."
            );

        }

        AppointmentStatus currentStatus =
                appointment.getStatus();

        if (currentStatus == newStatus) {

            return;

        }

        switch (currentStatus) {

            case BOOKED -> {

                if (

                        newStatus != AppointmentStatus.COMPLETED &&

                        newStatus != AppointmentStatus.CANCELLED &&

                        newStatus != AppointmentStatus.NO_SHOW

                ) {

                    throw new InvalidStatusTransitionException(

                            "BOOKED appointments can only become COMPLETED, CANCELLED or NO_SHOW."

                    );

                }

            }

            case COMPLETED ->

                    throw new InvalidStatusTransitionException(

                            "Completed appointments cannot be modified."

                    );

            case CANCELLED ->

                    throw new InvalidStatusTransitionException(

                            "Cancelled appointments cannot be modified."

                    );

            case NO_SHOW ->

                    throw new InvalidStatusTransitionException(

                            "No-show appointments cannot be modified."

                    );

        }

    }

    @Override
    public void validateReschedule(
            Appointment appointment
    ) {

        if (appointment == null) {

            throw new InvalidStatusTransitionException(

                    "Appointment not found."

            );

        }

        if (appointment.getStatus() != AppointmentStatus.BOOKED) {

            throw new InvalidStatusTransitionException(

                    "Only BOOKED appointments can be rescheduled."

            );

        }

    }

    @Override
    public void validateCancellation(
            Appointment appointment
    ) {

        if (appointment == null) {

            throw new InvalidStatusTransitionException(

                    "Appointment not found."

            );

        }

        if (appointment.getStatus() != AppointmentStatus.BOOKED) {

            throw new InvalidStatusTransitionException(

                    "Only BOOKED appointments can be cancelled."

            );

        }

    }

    @Override
    public void validateCompletion(
            Appointment appointment
    ) {

        if (appointment == null) {

            throw new InvalidStatusTransitionException(

                    "Appointment not found."

            );

        }

        if (appointment.getStatus() != AppointmentStatus.BOOKED) {

            throw new InvalidStatusTransitionException(

                    "Only BOOKED appointments can be completed."

            );

        }

    }

    @Override
    public void validateNoShow(
            Appointment appointment
    ) {

        if (appointment == null) {

            throw new InvalidStatusTransitionException(

                    "Appointment not found."

            );

        }

        if (appointment.getStatus() != AppointmentStatus.BOOKED) {

            throw new InvalidStatusTransitionException(

                    "Only BOOKED appointments can become NO_SHOW."

            );

        }

    }

    @Override
    public boolean isHistoryAppointment(
            Appointment appointment
    ) {

        if (appointment == null) {

            return false;

        }

        return appointment.getAppointmentDate()

                .isBefore(LocalDate.now())

                ||

                (

                        appointment.getAppointmentDate()

                                .isEqual(LocalDate.now())

                                &&

                                appointment.getEndTime()

                                        .isBefore(LocalTime.now())

                );

    }

}