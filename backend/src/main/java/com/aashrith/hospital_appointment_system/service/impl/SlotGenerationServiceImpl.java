package com.aashrith.hospital_appointment_system.service.impl;

import com.aashrith.hospital_appointment_system.dto.response.SlotResponse;
import com.aashrith.hospital_appointment_system.entity.Appointment;
import com.aashrith.hospital_appointment_system.entity.Doctor;
import com.aashrith.hospital_appointment_system.enums.AppointmentStatus;
import com.aashrith.hospital_appointment_system.exception.DoctorNotFoundException;
import com.aashrith.hospital_appointment_system.repository.AppointmentRepository;
import com.aashrith.hospital_appointment_system.repository.DoctorRepository;
import com.aashrith.hospital_appointment_system.service.SlotGenerationService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class SlotGenerationServiceImpl implements SlotGenerationService {

    private final DoctorRepository doctorRepository;
    private final AppointmentRepository appointmentRepository;

    public SlotGenerationServiceImpl(
            DoctorRepository doctorRepository,
            AppointmentRepository appointmentRepository
    ) {

        this.doctorRepository = doctorRepository;
        this.appointmentRepository = appointmentRepository;

    }

    @Override
    public List<SlotResponse> getAvailableSlots(

            Long doctorId,
            LocalDate appointmentDate

    ) {

        Doctor doctor = doctorRepository
                .findById(doctorId)
                .orElseThrow(() ->
                        new DoctorNotFoundException(
                                "Doctor not found with id : " + doctorId
                        )
                );

        if (!doctor.getActive()) {

            throw new DoctorNotFoundException(
                    "Doctor is currently inactive."
            );

        }

        if (appointmentDate.isBefore(LocalDate.now())) {

            return List.of();

        }

        List<Appointment> bookedAppointments =
                appointmentRepository.findByDoctorAndAppointmentDateAndStatusNot(

                        doctor,
                        appointmentDate,
                        AppointmentStatus.CANCELLED

                );

        Set<LocalTime> occupiedSlots = new HashSet<>(
                bookedAppointments.size()
        );

        for (Appointment appointment : bookedAppointments) {

            occupiedSlots.add(
                    appointment.getStartTime()
            );

        }

        List<SlotResponse> availableSlots = new ArrayList<>();

        LocalTime slotStart = doctor.getWorkStart();

        while (

                slotStart
                        .plusMinutes(
                                doctor.getSlotMinutes()
                        )
                        .compareTo(
                                doctor.getWorkEnd()
                        ) <= 0

        ) {

            LocalTime slotEnd = slotStart.plusMinutes(
                    doctor.getSlotMinutes()
            );

            if (!occupiedSlots.contains(slotStart)) {

                availableSlots.add(

                        SlotResponse.builder()

                                .startTime(slotStart)

                                .endTime(slotEnd)

                                .available(true)

                                .build()

                );

            }

            slotStart = slotStart.plusMinutes(

                    doctor.getSlotMinutes()

            );

        }

        return availableSlots;

    }

}