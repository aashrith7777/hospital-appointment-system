

package com.aashrith.hospital_appointment_system.service.impl;

import com.aashrith.hospital_appointment_system.dto.request.DoctorRequest;
import com.aashrith.hospital_appointment_system.dto.response.DoctorReportResponse;
import com.aashrith.hospital_appointment_system.dto.response.DoctorResponse;
import com.aashrith.hospital_appointment_system.entity.Doctor;
import com.aashrith.hospital_appointment_system.enums.Specialization;
import com.aashrith.hospital_appointment_system.exception.DoctorNotFoundException;
import com.aashrith.hospital_appointment_system.exception.InvalidSlotException;
import com.aashrith.hospital_appointment_system.repository.DoctorRepository;
import com.aashrith.hospital_appointment_system.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;

    // =====================================================
    // CREATE
    // =====================================================

    @Override
    public DoctorResponse createDoctor(
            DoctorRequest request
    ) {
        validateWorkingHours(request);
        validateSlotDuration(request);

        if (

                doctorRepository
                        .existsByNameIgnoreCaseAndHospitalNameIgnoreCase(

                                request.getName(),

                                request.getHospitalName()

                        )

        ) {

            throw new IllegalArgumentException(

                    "Doctor already exists in this hospital."

            );

        }

        Doctor doctor = Doctor.builder()

                .name(request.getName().trim())

                .specialization(request.getSpecialization())

                .qualification(request.getQualification().trim())

                .experience(request.getExperience())

                .hospitalName(request.getHospitalName().trim())

                .workStart(request.getWorkStart())

                .workEnd(request.getWorkEnd())

                .slotMinutes(request.getSlotMinutes())

                .active(true)

                .build();

        return mapToResponse(

                doctorRepository.save(doctor)

        );

    }

    // =====================================================
    // UPDATE
    // =====================================================

    @Override
    public DoctorResponse updateDoctor(

            Long doctorId,

            DoctorRequest request

    ) {
        validateWorkingHours(request);
        validateSlotDuration(request);

        Doctor doctor = doctorRepository

                .findById(doctorId)

                .orElseThrow(() ->

                        new DoctorNotFoundException(

                                "Doctor not found : " + doctorId

                        )

                );

        doctor.setName(

                request.getName().trim()

        );

        doctor.setSpecialization(

                request.getSpecialization()

        );

        doctor.setQualification(

                request.getQualification().trim()

        );

        doctor.setExperience(

                request.getExperience()

        );

        doctor.setHospitalName(

                request.getHospitalName().trim()

        );

        doctor.setWorkStart(

                request.getWorkStart()

        );

        doctor.setWorkEnd(

                request.getWorkEnd()

        );

        doctor.setSlotMinutes(

                request.getSlotMinutes()

        );

        return mapToResponse(

                doctorRepository.save(

                        doctor

                )

        );

    }
        // =====================================================
    // DELETE
    // =====================================================

    @Override
    public void deleteDoctor(
            Long doctorId
    ) {

        Doctor doctor = doctorRepository

                .findById(doctorId)

                .orElseThrow(() ->

                        new DoctorNotFoundException(

                                "Doctor not found : " + doctorId

                        )

                );

        doctor.setActive(false);

        doctorRepository.save(doctor);

    }

    // =====================================================
    // GET ALL
    // =====================================================

    @Override
    @Transactional(readOnly = true)
    public List<DoctorResponse> getAllDoctors() {

        return doctorRepository

                .findByActiveTrueOrderByNameAsc()

                .stream()

                .map(this::mapToResponse)

                .toList();

    }

    @Override
    @Transactional(readOnly = true)
    public Page<DoctorResponse> getAllDoctors(
            Pageable pageable
    ) {

        return doctorRepository

                .findByActiveTrue(pageable)

                .map(this::mapToResponse);

    }

    // =====================================================
    // GET BY ID
    // =====================================================

    @Override
    @Transactional(readOnly = true)
    public DoctorResponse getDoctorById(
            Long doctorId
    ) {

        Doctor doctor = doctorRepository

                .findByIdAndActiveTrue(doctorId)

                .orElseThrow(() ->

                        new DoctorNotFoundException(

                                "Doctor not found : " + doctorId

                        )

                );

        return mapToResponse(

                doctor

        );

    }
        // =====================================================
    // SPECIALIZATION
    // =====================================================

    @Override
    @Transactional(readOnly = true)
    public List<DoctorResponse> getDoctorsBySpecialization(
            String specialization
    ) {

        try {

            Specialization specializationEnum =

                    Specialization.valueOf(

                            specialization

                                    .trim()

                                    .toUpperCase()

                    );

            return doctorRepository

                    .findBySpecializationAndActiveTrue(

                            specializationEnum

                    )

                    .stream()

                    .map(this::mapToResponse)

                    .toList();

        }

        catch (IllegalArgumentException ex) {

            throw new InvalidSlotException(

                    "Invalid specialization : "

                            + specialization

            );

        }

    }

    @Override
    @Transactional(readOnly = true)
    public Page<DoctorResponse> getDoctorsBySpecialization(

            String specialization,

            Pageable pageable

    ) {

        try {

            Specialization specializationEnum =

                    Specialization.valueOf(

                            specialization

                                    .trim()

                                    .toUpperCase()

                    );

            return doctorRepository

                    .findBySpecializationAndActiveTrue(

                            specializationEnum,

                            pageable

                    )

                    .map(this::mapToResponse);

        }

        catch (IllegalArgumentException ex) {

            throw new InvalidSlotException(

                    "Invalid specialization : "

                            + specialization

            );

        }

    }

    // =====================================================
    // SEARCH
    // =====================================================

    @Override
    @Transactional(readOnly = true)
    public Page<DoctorResponse> searchDoctorName(

            String keyword,

            Pageable pageable

    ) {

        return doctorRepository

                .searchDoctorName(

                        keyword,

                        pageable

                )

                .map(this::mapToResponse);

    }

    @Override
    @Transactional(readOnly = true)
    public Page<DoctorResponse> searchHospital(

            String keyword,

            Pageable pageable

    ) {

        return doctorRepository

                .searchHospital(

                        keyword,

                        pageable

                )

                .map(this::mapToResponse);

    }

    @Override
    @Transactional(readOnly = true)
    public Page<DoctorResponse> search(

            String keyword,

            Pageable pageable

    ) {

        return doctorRepository

                .search(

                        keyword,

                        pageable

                )

                .map(this::mapToResponse);

    }
        // =====================================================
    // DASHBOARD
    // =====================================================

    @Override
    @Transactional(readOnly = true)
    public long totalDoctors() {

        return doctorRepository.count();

    }

    @Override
    @Transactional(readOnly = true)
    public long activeDoctors() {

        return doctorRepository.countByActiveTrue();

    }

    // =====================================================
    // REPORTS
    // =====================================================

    @Override
    @Transactional(readOnly = true)
    public List<DoctorReportResponse> doctorReport() {

        return doctorRepository

                .findByActiveTrueOrderByNameAsc()

                .stream()

                .map(this::mapDoctorReport)

                .toList();

    }

    // =====================================================
    // REPORT MAPPING
    // =====================================================

    private DoctorReportResponse mapDoctorReport(
            Doctor doctor
    ) {

        return DoctorReportResponse.builder()

                .doctorId(
                        doctor.getId()
                )

                .doctorName(
                        doctor.getName()
                )

                .specialization(
                        doctor.getSpecialization().name()
                )

                .hospitalName(
                        doctor.getHospitalName()
                )

                .totalAppointments(
                        0L
                )

                .bookedAppointments(
                        0L
                )

                .completedAppointments(
                        0L
                )

                .cancelledAppointments(
                        0L
                )

                .noShowAppointments(
                        0L
                )

                .build();

    }
        // =====================================================
    // RESPONSE MAPPING
    // =====================================================

    private DoctorResponse mapToResponse(
            Doctor doctor
    ) {

        return DoctorResponse.builder()

                .id(
                        doctor.getId()
                )

                .name(
                        doctor.getName()
                )

                .specialization(
                        doctor.getSpecialization()
                )

                .qualification(
                        doctor.getQualification()
                )

                .experience(
                        doctor.getExperience()
                )

                .hospitalName(
                        doctor.getHospitalName()
                )

                .workStart(
                        doctor.getWorkStart()
                )

                .workEnd(
                        doctor.getWorkEnd()
                )

                .slotMinutes(
                        doctor.getSlotMinutes()
                )

                .active(
                        doctor.getActive()
                )

                .build();

    }

    // =====================================================
    // VALIDATION HELPERS
    // =====================================================

    private void validateWorkingHours(
            DoctorRequest request
    ) {

        if (request.getWorkStart().isAfter(request.getWorkEnd())) {

            throw new InvalidSlotException(
                    "Working start time must be before end time."
            );

        }

    }

    private void validateSlotDuration(
            DoctorRequest request
    ) {

        if (request.getSlotMinutes() <= 0) {

            throw new InvalidSlotException(
                    "Slot duration must be greater than zero."
            );

        }

    }

}