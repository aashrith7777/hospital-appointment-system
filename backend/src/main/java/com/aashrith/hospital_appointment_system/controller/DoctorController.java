package com.aashrith.hospital_appointment_system.controller;

import com.aashrith.hospital_appointment_system.dto.request.DoctorRequest;
import com.aashrith.hospital_appointment_system.dto.response.DoctorResponse;
import com.aashrith.hospital_appointment_system.dto.response.SlotResponse;
import com.aashrith.hospital_appointment_system.service.DoctorService;
import com.aashrith.hospital_appointment_system.service.SlotGenerationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class DoctorController {

    private final DoctorService doctorService;

    private final SlotGenerationService slotGenerationService;

    // ==========================
    // PUBLIC
    // ==========================

    @GetMapping
    public ResponseEntity<List<DoctorResponse>> getDoctors(

            @RequestParam(required = false)
            String specialization

    ) {

        if (specialization == null || specialization.isBlank()) {

            return ResponseEntity.ok(

                    doctorService.getAllDoctors()

            );

        }

        return ResponseEntity.ok(

                doctorService.getDoctorsBySpecialization(
                        specialization
                )

        );

    }

    @GetMapping("/{doctorId}")
    public ResponseEntity<DoctorResponse> getDoctorById(

            @PathVariable Long doctorId

    ) {

        return ResponseEntity.ok(

                doctorService.getDoctorById(
                        doctorId
                )

        );

    }

    @GetMapping("/{doctorId}/slots")
    public ResponseEntity<List<SlotResponse>> getAvailableSlots(

            @PathVariable Long doctorId,

            @RequestParam LocalDate date

    ) {

        return ResponseEntity.ok(

                slotGenerationService.getAvailableSlots(

                        doctorId,

                        date

                )

        );

    }

    // ==========================
    // ADMIN
    // ==========================

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<DoctorResponse> createDoctor(

            @Valid
            @RequestBody
            DoctorRequest request

    ) {

        DoctorResponse response =

                doctorService.createDoctor(
                        request
                );

        return ResponseEntity

                .status(HttpStatus.CREATED)

                .body(response);

    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{doctorId}")
    public ResponseEntity<DoctorResponse> updateDoctor(

            @PathVariable Long doctorId,

            @Valid
            @RequestBody
            DoctorRequest request

    ) {

        return ResponseEntity.ok(

                doctorService.updateDoctor(

                        doctorId,

                        request

                )

        );

    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{doctorId}")
    public ResponseEntity<Void> deleteDoctor(

            @PathVariable Long doctorId

    ) {

        doctorService.deleteDoctor(
                doctorId
        );

        return ResponseEntity.noContent().build();

    }

}