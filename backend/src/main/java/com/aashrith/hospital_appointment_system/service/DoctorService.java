package com.aashrith.hospital_appointment_system.service;

import com.aashrith.hospital_appointment_system.dto.request.DoctorRequest;
import com.aashrith.hospital_appointment_system.dto.response.DoctorReportResponse;
import com.aashrith.hospital_appointment_system.dto.response.DoctorResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface DoctorService {

    // =====================================================
    // CRUD
    // =====================================================

    DoctorResponse createDoctor(
            DoctorRequest request
    );

    DoctorResponse updateDoctor(
            Long doctorId,
            DoctorRequest request
    );

    void deleteDoctor(
            Long doctorId
    );

    // =====================================================
    // Retrieval
    // =====================================================

    List<DoctorResponse> getAllDoctors();

    Page<DoctorResponse> getAllDoctors(
            Pageable pageable
    );

    DoctorResponse getDoctorById(
            Long doctorId
    );

    List<DoctorResponse> getDoctorsBySpecialization(
            String specialization
    );

    Page<DoctorResponse> getDoctorsBySpecialization(
            String specialization,
            Pageable pageable
    );

    // =====================================================
    // Search
    // =====================================================

    Page<DoctorResponse> searchDoctorName(
            String keyword,
            Pageable pageable
    );

    Page<DoctorResponse> searchHospital(
            String keyword,
            Pageable pageable
    );

    Page<DoctorResponse> search(
            String keyword,
            Pageable pageable
    );

    // =====================================================
    // Dashboard
    // =====================================================

    long totalDoctors();

    long activeDoctors();

    // =====================================================
    // Reports
    // =====================================================

    List<DoctorReportResponse> doctorReport();

}