package com.aashrith.hospital_appointment_system.service;

import com.aashrith.hospital_appointment_system.dto.response.DoctorReportResponse;
import com.aashrith.hospital_appointment_system.dto.response.ReportSummaryResponse;

import java.util.List;

public interface ReportService {

    ReportSummaryResponse getSummary();

    List<DoctorReportResponse> doctorReport();

}