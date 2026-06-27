



package com.aashrith.hospital_appointment_system.service.impl;

import com.aashrith.hospital_appointment_system.dto.request.AppointmentRequest;
import com.aashrith.hospital_appointment_system.dto.request.RescheduleRequest;
import com.aashrith.hospital_appointment_system.dto.request.StatusUpdateRequest;
import com.aashrith.hospital_appointment_system.dto.response.AppointmentResponse;
import com.aashrith.hospital_appointment_system.dto.response.DashboardResponse;
import com.aashrith.hospital_appointment_system.dto.response.DoctorReportResponse;
import com.aashrith.hospital_appointment_system.dto.response.StatisticsResponse;
import com.aashrith.hospital_appointment_system.entity.Appointment;
import com.aashrith.hospital_appointment_system.entity.Doctor;
import com.aashrith.hospital_appointment_system.enums.AppointmentStatus;
import com.aashrith.hospital_appointment_system.exception.AppointmentNotFoundException;
import com.aashrith.hospital_appointment_system.exception.DoctorNotFoundException;
import com.aashrith.hospital_appointment_system.exception.SlotAlreadyBookedException;
import com.aashrith.hospital_appointment_system.repository.AppointmentRepository;
import com.aashrith.hospital_appointment_system.repository.DoctorRepository;
import com.aashrith.hospital_appointment_system.service.AppointmentLifeCycleService;
import com.aashrith.hospital_appointment_system.service.AppointmentService;
import com.aashrith.hospital_appointment_system.service.AppointmentValidationService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import com.aashrith.hospital_appointment_system.dto.response.DoctorReportResponse;
import com.aashrith.hospital_appointment_system.dto.response.StatisticsResponse;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import com.aashrith.hospital_appointment_system.dto.response.DashboardResponse;

@Service
@Transactional
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final AppointmentValidationService validationService;
    private final AppointmentLifeCycleService lifeCycleService;
    public AppointmentServiceImpl(
            AppointmentRepository appointmentRepository,
            DoctorRepository doctorRepository,
            AppointmentValidationService validationService,
            AppointmentLifeCycleService lifeCycleService
    ) {

        this.appointmentRepository = appointmentRepository;
        this.doctorRepository = doctorRepository;
        this.validationService = validationService;
        this.lifeCycleService = lifeCycleService;
        
    }
    

@Override
@Transactional(readOnly = true)
public List<AppointmentResponse> getAppointmentHistory(
        String patientEmail
) {

    return appointmentRepository

            .appointmentHistory(
                    patientEmail.trim().toLowerCase()
            )

            .stream()

            .map(this::mapToResponse)

            .toList();

}



@Override
@Transactional(readOnly = true)
public Page<AppointmentResponse> getAppointmentsByDate(
        LocalDate appointmentDate,
        Pageable pageable
) {

    return appointmentRepository

            .findByAppointmentDate(
                    appointmentDate,
                    pageable
            )

            .map(this::mapToResponse);

}



    @Override
    public AppointmentResponse bookAppointment(AppointmentRequest request) {

        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() ->
                        new DoctorNotFoundException(
                                "Doctor not found with id : "
                                        + request.getDoctorId()));

        validationService.validateAppointmentRequest(
                request,
                doctor
        );

        LocalTime endTime =
                request.getStartTime()
                        .plusMinutes(
                                doctor.getSlotMinutes()
                        );

        Appointment appointment = Appointment.builder()

                .doctor(doctor)

                .patientName(
                        request.getPatientName().trim()
                )

                .patientEmail(
                        request.getPatientEmail()
                                .trim()
                                .toLowerCase()
                )

                .patientPhone(
                        request.getPatientPhone().trim()
                )

                .reason(
                        request.getReason().trim()
                )

                .appointmentDate(
                        request.getAppointmentDate()
                )

                .startTime(
                        request.getStartTime()
                )

                .endTime(endTime)

                .status(AppointmentStatus.BOOKED)

                .build();

        try {

            Appointment savedAppointment =
                    appointmentRepository.save(appointment);

            return mapToResponse(savedAppointment);

        }

        catch (DataIntegrityViolationException ex) {

            throw new SlotAlreadyBookedException(
                    "This appointment slot has just been booked by another patient."
            );

        }

    }

    @Override
    public List<AppointmentResponse> getAppointmentsByPatientEmail(
            String patientEmail
    ) {

        if (patientEmail == null ||
                patientEmail.isBlank()) {

            throw new IllegalArgumentException(
                    "Patient email is required."
            );

        }

        return appointmentRepository

                .findByPatientEmail(
                        patientEmail.trim().toLowerCase()
                )

                .stream()

                .map(this::mapToResponse)

                .toList();

    }

    @Override
    public AppointmentResponse cancelAppointment(
            Long appointmentId
    ) {

        Appointment appointment =
                appointmentRepository.findById(appointmentId)

                        .orElseThrow(() ->

                                new AppointmentNotFoundException(

                                        "Appointment not found with id : "

                                                + appointmentId

                                )

                        );

        lifeCycleService.validateStatusTransition(

                appointment,

                AppointmentStatus.CANCELLED

        );

        appointment.setStatus(
                AppointmentStatus.CANCELLED
        );

        return mapToResponse(

                appointmentRepository.save(
                        appointment
                )

        );

    }

    @Override
    public AppointmentResponse updateAppointmentStatus(

            Long appointmentId,

            StatusUpdateRequest request

    ) {

        Appointment appointment =
                appointmentRepository.findById(
                                appointmentId
                        )

                        .orElseThrow(() ->

                                new AppointmentNotFoundException(

                                        "Appointment not found with id : "

                                                + appointmentId

                                )

                        );

        lifeCycleService.validateStatusTransition(

                appointment,

                request.getStatus()

        );

        if (appointment.getStatus() == request.getStatus()) {

            return mapToResponse(
                    appointment
            );

        }

        appointment.setStatus(
                request.getStatus()
        );

        return mapToResponse(

                appointmentRepository.save(
                        appointment
                )

        );

    }
    @Override
public DashboardResponse getDashboard() {

    throw new UnsupportedOperationException(
            "Not implemented yet."
    );

}
@Override
public List<AppointmentResponse> getAppointmentsByDoctorAndDate(
        Long doctorId,
        LocalDate appointmentDate
) {

    return appointmentRepository

            .findDoctorSchedule(
                    doctorId,
                    appointmentDate
            )

            .stream()

            .map(a -> AppointmentResponse.builder()

                    .id(a.getId())

                    .doctorName(a.getDoctor().getName())

                    .specialization(
                            a.getDoctor().getSpecialization().name()
                    )

                    .patientName(a.getPatientName())

                    .patientEmail(a.getPatientEmail())

                    .patientPhone(a.getPatientPhone())

                    .reason(a.getReason())

                    .appointmentDate(a.getAppointmentDate())

                    .startTime(a.getStartTime())

                    .endTime(a.getEndTime())

                    .status(a.getStatus())

                    .build())

            .toList();

}
        @Override
public List<DoctorReportResponse> specializationWiseReport() {

    throw new UnsupportedOperationException("Not implemented yet");

}

        @Override
        public Page<AppointmentResponse> getAllAppointments(
                Pageable pageable
        ) {

        throw new UnsupportedOperationException(
                "Not implemented yet."
        );

        }
        @Override
        public AppointmentResponse rescheduleAppointment(
                Long appointmentId,
                RescheduleRequest request
        ) {
        throw new UnsupportedOperationException("Not implemented yet");
        }

        @Override
        public List<DoctorReportResponse> doctorWiseReport() {

        throw new UnsupportedOperationException(
                "Not implemented yet."
        );

        }

    @Override
    public List<AppointmentResponse> getAllAppointments() {

        return appointmentRepository

                .findAllByOrderByAppointmentDateAscStartTimeAsc()

                .stream()

                .map(this::mapToResponse)

                .toList();

    }

    private AppointmentResponse mapToResponse(
            Appointment appointment
    ) {

        return AppointmentResponse.builder()

                .id(
                        appointment.getId()
                )

                .doctorName(
                        appointment.getDoctor().getName()
                )

                .specialization(
                        appointment.getDoctor()
                                .getSpecialization()
                                .name()
                )

                .patientName(
                        appointment.getPatientName()
                )

                .patientEmail(
                        appointment.getPatientEmail()
                )

                .patientPhone(
                        appointment.getPatientPhone()
                )

                .reason(
                        appointment.getReason()
                )

                .appointmentDate(
                        appointment.getAppointmentDate()
                )

                .startTime(
                        appointment.getStartTime()
                )

                .endTime(
                        appointment.getEndTime()
                )

                .status(
                        appointment.getStatus()
                )

                .build();

    }
        @Override
@Transactional(readOnly = true)
public Page<AppointmentResponse> getAppointmentsByDoctor(
        Long doctorId,
        Pageable pageable
) {

    Doctor doctor = doctorRepository

            .findById(doctorId)

            .orElseThrow(() ->

                    new DoctorNotFoundException(
                            "Doctor not found."
                    )
            );

    return appointmentRepository

            .findByDoctor(
                    doctor,
                    pageable
            )

            .map(this::mapToResponse);

}

}




// package com.aashrith.hospital_appointment_system.service.impl;

// import com.aashrith.hospital_appointment_system.dto.request.AppointmentRequest;
// import com.aashrith.hospital_appointment_system.dto.request.RescheduleRequest;
// import com.aashrith.hospital_appointment_system.dto.request.StatusUpdateRequest;
// import com.aashrith.hospital_appointment_system.dto.response.AppointmentResponse;
// import com.aashrith.hospital_appointment_system.dto.response.DashboardResponse;
// import com.aashrith.hospital_appointment_system.dto.response.DoctorReportResponse;
// import com.aashrith.hospital_appointment_system.entity.Appointment;
// import com.aashrith.hospital_appointment_system.entity.Doctor;
// import com.aashrith.hospital_appointment_system.enums.AppointmentStatus;
// import com.aashrith.hospital_appointment_system.exception.AppointmentNotFoundException;
// import com.aashrith.hospital_appointment_system.exception.DoctorNotFoundException;
// import com.aashrith.hospital_appointment_system.exception.SlotAlreadyBookedException;
// import com.aashrith.hospital_appointment_system.repository.AppointmentRepository;
// import com.aashrith.hospital_appointment_system.repository.DoctorRepository;
// import com.aashrith.hospital_appointment_system.service.AppointmentLifeCycleService;
// import com.aashrith.hospital_appointment_system.service.AppointmentService;
// import com.aashrith.hospital_appointment_system.service.AppointmentValidationService;
// import lombok.RequiredArgsConstructor;
// import org.springframework.dao.DataIntegrityViolationException;
// import org.springframework.data.domain.Page;
// import org.springframework.data.domain.Pageable;
// import org.springframework.stereotype.Service;
// import org.springframework.transaction.annotation.Transactional;

// import java.time.LocalDate;
// import java.time.LocalTime;
// import java.util.List;

// @Service
// @Transactional
// @RequiredArgsConstructor
// public class AppointmentServiceImpl implements AppointmentService {

//     private final AppointmentRepository appointmentRepository;
//     private final DoctorRepository doctorRepository;
//     private final AppointmentValidationService validationService;
//     private final AppointmentLifeCycleService lifeCycleService;

//     // ==========================================================
//     // BOOK APPOINTMENT
//     // ==========================================================

//     @Override
//     public AppointmentResponse bookAppointment(
//             AppointmentRequest request
//     ) {

//         Doctor doctor = doctorRepository.findById(
//                         request.getDoctorId()
//                 )
//                 .orElseThrow(() ->
//                         new DoctorNotFoundException(
//                                 "Doctor not found with id : "
//                                         + request.getDoctorId()
//                         ));

//         validationService.validateAppointmentRequest(
//                 request,
//                 doctor
//         );

//         LocalTime endTime = request.getStartTime()
//                 .plusMinutes(doctor.getSlotMinutes());

//         Appointment appointment = Appointment.builder()
//                 .doctor(doctor)
//                 .patientName(request.getPatientName().trim())
//                 .patientEmail(request.getPatientEmail().trim().toLowerCase())
//                 .patientPhone(request.getPatientPhone().trim())
//                 .reason(request.getReason().trim())
//                 .appointmentDate(request.getAppointmentDate())
//                 .startTime(request.getStartTime())
//                 .endTime(endTime)
//                 .status(AppointmentStatus.BOOKED)
//                 .build();

//         try {

//             appointment = appointmentRepository.save(
//                     appointment
//             );

//             return mapToResponse(
//                     appointment
//             );

//         } catch (DataIntegrityViolationException ex) {

//             throw new SlotAlreadyBookedException(
//                     "This slot has already been booked."
//             );

//         }

//     }

//         // ==========================================================
//     // CANCEL APPOINTMENT
//     // ==========================================================

//     @Override
//     public AppointmentResponse cancelAppointment(
//             Long appointmentId
//     ) {

//         Appointment appointment = appointmentRepository

//                 .findById(appointmentId)

//                 .orElseThrow(() ->

//                         new AppointmentNotFoundException(

//                                 "Appointment not found with id : "
//                                         + appointmentId

//                         )

//                 );

//         lifeCycleService.validateCancellation(
//                 appointment
//         );

//         appointment.setStatus(
//                 AppointmentStatus.CANCELLED
//         );

//         appointment = appointmentRepository.save(
//                 appointment
//         );

//         return mapToResponse(
//                 appointment
//         );

//     }

//     // ==========================================================
//     // RESCHEDULE APPOINTMENT
//     // ==========================================================

//     @Override
//     public AppointmentResponse rescheduleAppointment(

//             Long appointmentId,

//             RescheduleRequest request

//     ) {

//         Appointment appointment = appointmentRepository

//                 .findById(appointmentId)

//                 .orElseThrow(() ->

//                         new AppointmentNotFoundException(

//                                 "Appointment not found with id : "
//                                         + appointmentId

//                         )

//                 );

//         lifeCycleService.validateReschedule(
//                 appointment
//         );

//         Doctor doctor = appointment.getDoctor();

//         validationService.validateRescheduleRequest(

//                 appointment,

//                 request,

//                 doctor

//         );

//         appointment.setAppointmentDate(
//                 request.getAppointmentDate()
//         );

//         appointment.setStartTime(
//                 request.getStartTime()
//         );

//         appointment.setEndTime(

//                 request.getStartTime()

//                         .plusMinutes(

//                                 doctor.getSlotMinutes()

//                         )

//         );

//         appointment = appointmentRepository.save(
//                 appointment
//         );

//         return mapToResponse(
//                 appointment
//         );

//     }

//     // ==========================================================
//     // UPDATE STATUS
//     // ==========================================================

//     @Override
//     public AppointmentResponse updateAppointmentStatus(

//             Long appointmentId,

//             StatusUpdateRequest request

//     ) {

//         Appointment appointment = appointmentRepository

//                 .findById(appointmentId)

//                 .orElseThrow(() ->

//                         new AppointmentNotFoundException(

//                                 "Appointment not found with id : "
//                                         + appointmentId

//                         )

//                 );

//         lifeCycleService.validateStatusTransition(

//                 appointment,

//                 request.getStatus()

//         );

//         appointment.setStatus(
//                 request.getStatus()
//         );

//         appointment = appointmentRepository.save(
//                 appointment
//         );

//         return mapToResponse(
//                 appointment
//         );

//     }
//         // ==========================================================
//     // PATIENT APPOINTMENTS
//     // ==========================================================

//     @Override
//     @Transactional(readOnly = true)
//     public List<AppointmentResponse> getAppointmentsByPatientEmail(
//             String patientEmail
//     ) {

//         if (patientEmail == null || patientEmail.isBlank()) {

//             throw new IllegalArgumentException(
//                     "Patient email is required."
//             );

//         }

//         return appointmentRepository

//                 .findByPatientEmailOrderByAppointmentDateDescStartTimeDesc(
//                         patientEmail.trim().toLowerCase()
//                 )

//                 .stream()

//                 .map(this::mapToResponse)

//                 .toList();

//     }

//     // ==========================================================
//     // APPOINTMENT HISTORY
//     // ==========================================================

//     @Override
//     @Transactional(readOnly = true)
//     public List<AppointmentResponse> getAppointmentHistory(
//             String patientEmail
//     ) {

//         if (patientEmail == null || patientEmail.isBlank()) {

//             throw new IllegalArgumentException(
//                     "Patient email is required."
//             );

//         }

//         return appointmentRepository

//                 .appointmentHistory(
//                         patientEmail.trim().toLowerCase()
//                 )

//                 .stream()

//                 .filter(
//                         lifeCycleService::isHistoryAppointment
//                 )

//                 .map(this::mapToResponse)

//                 .toList();

//     }

//     // ==========================================================
//     // ADMIN
//     // ==========================================================

//     @Override
//     @Transactional(readOnly = true)
//     public List<AppointmentResponse> getAllAppointments() {

//         return appointmentRepository

//                 .findAllByOrderByAppointmentDateAscStartTimeAsc()

//                 .stream()

//                 .map(this::mapToResponse)

//                 .toList();

//     }

//     @Override
//     @Transactional(readOnly = true)
//     public Page<AppointmentResponse> getAllAppointments(
//             Pageable pageable
//     ) {

//         validationService.validatePagination(
//                 pageable
//         );

//         return appointmentRepository

//                 .findAll(pageable)

//                 .map(this::mapToResponse);

//     }

//     // ==========================================================
//     // FILTERS
//     // ==========================================================

//     @Override
//     @Transactional(readOnly = true)
//     public Page<AppointmentResponse> getAppointmentsByDoctor(

//             Long doctorId,

//             Pageable pageable

//     ) {

//         validationService.validatePagination(
//                 pageable
//         );

//         Doctor doctor = doctorRepository

//                 .findById(doctorId)

//                 .orElseThrow(() ->
//                         new DoctorNotFoundException(
//                                 "Doctor not found : " + doctorId
//                         ));

//         return appointmentRepository

//                 .findByDoctor(
//                         doctor,
//                         pageable
//                 )

//                 .map(this::mapToResponse);

//     }

//     @Override
//     @Transactional(readOnly = true)
//     public Page<AppointmentResponse> getAppointmentsByDate(

//             LocalDate appointmentDate,

//             Pageable pageable

//     ) {

//         validationService.validatePagination(
//                 pageable
//         );

//         return appointmentRepository

//                 .findByAppointmentDate(
//                         appointmentDate,
//                         pageable
//                 )

//                 .map(this::mapToResponse);

//     }











