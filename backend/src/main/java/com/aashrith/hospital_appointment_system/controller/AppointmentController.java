package com.aashrith.hospital_appointment_system.controller;

import com.aashrith.hospital_appointment_system.dto.request.AppointmentRequest;
import com.aashrith.hospital_appointment_system.dto.request.RescheduleRequest;
import com.aashrith.hospital_appointment_system.dto.request.StatusUpdateRequest;
import com.aashrith.hospital_appointment_system.dto.response.AppointmentResponse;
import com.aashrith.hospital_appointment_system.service.AppointmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AppointmentController {

    private final AppointmentService appointmentService;

    // ==========================
    // PATIENT
    // ==========================

    @PreAuthorize("hasAnyRole('PATIENT','ADMIN')")
    @PostMapping
    public ResponseEntity<AppointmentResponse> bookAppointment(

            @Valid
            @RequestBody
            AppointmentRequest request

    ) {

        AppointmentResponse response =
                appointmentService.bookAppointment(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);

    }

    @PreAuthorize("hasAnyRole('PATIENT','ADMIN')")
    @GetMapping
    public ResponseEntity<List<AppointmentResponse>> getAppointments(

            @RequestParam String patientEmail

    ) {

        return ResponseEntity.ok(

                appointmentService.getAppointmentsByPatientEmail(
                        patientEmail
                )

        );

    }

    @PreAuthorize("hasAnyRole('PATIENT','ADMIN')")
    @PostMapping("/{appointmentId}/cancel")
    public ResponseEntity<AppointmentResponse> cancelAppointment(

            @PathVariable Long appointmentId

    ) {

        return ResponseEntity.ok(

                appointmentService.cancelAppointment(
                        appointmentId
                )

        );

    }

    @PreAuthorize("hasAnyRole('PATIENT','ADMIN')")
    @PatchMapping("/{appointmentId}/reschedule")
    public ResponseEntity<AppointmentResponse> rescheduleAppointment(

            @PathVariable Long appointmentId,

            @Valid
            @RequestBody
            RescheduleRequest request

    ) {

        return ResponseEntity.ok(

                appointmentService.rescheduleAppointment(

                        appointmentId,

                        request

                )

        );

    }

    @PreAuthorize("hasAnyRole('PATIENT','ADMIN')")
    @GetMapping("/history")
    public ResponseEntity<List<AppointmentResponse>> appointmentHistory(

            @RequestParam String patientEmail

    ) {

        return ResponseEntity.ok(

                appointmentService.getAppointmentHistory(
                        patientEmail
                )

        );

    }

    // ==========================
    // ADMIN
    // ==========================

    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/{appointmentId}/status")
    public ResponseEntity<AppointmentResponse> updateStatus(

            @PathVariable Long appointmentId,

            @Valid
            @RequestBody
            StatusUpdateRequest request

    ) {

        return ResponseEntity.ok(

                appointmentService.updateAppointmentStatus(

                        appointmentId,

                        request

                )

        );

    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public ResponseEntity<List<AppointmentResponse>> getAllAppointments() {

        return ResponseEntity.ok(

                appointmentService.getAllAppointments()

        );

    }
    


@GetMapping("/doctor/{doctorId}/date")

public List<AppointmentResponse> getAppointmentsByDoctorAndDate(

        @PathVariable Long doctorId,

        @RequestParam LocalDate date

){

    return appointmentService

            .getAppointmentsByDoctorAndDate(

                    doctorId,

                    date

            );

}

}