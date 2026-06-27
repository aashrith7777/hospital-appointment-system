package com.aashrith.hospital_appointment_system.controller;

import com.aashrith.hospital_appointment_system.dto.response.DoctorReportResponse;
import com.aashrith.hospital_appointment_system.dto.response.ReportSummaryResponse;
import com.aashrith.hospital_appointment_system.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ReportController {

    private final ReportService reportService;

    // =====================================================
    // Summary Report
    // =====================================================

    @GetMapping("/summary")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ReportSummaryResponse> getSummary() {

        return ResponseEntity.ok(
                reportService.getSummary()
        );

    }

    // =====================================================
    // Doctor Report
    // =====================================================

    @GetMapping("/doctors")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<DoctorReportResponse>> doctorReport() {

        return ResponseEntity.ok(
                reportService.doctorReport()
        );

    }

}