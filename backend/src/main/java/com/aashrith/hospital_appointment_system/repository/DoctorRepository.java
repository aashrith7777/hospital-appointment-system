package com.aashrith.hospital_appointment_system.repository;

import com.aashrith.hospital_appointment_system.entity.Doctor;
import com.aashrith.hospital_appointment_system.enums.Specialization;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    // =====================================================
    // Active Doctors
    // =====================================================

    List<Doctor> findByActiveTrue();

    Page<Doctor> findByActiveTrue(
            Pageable pageable
    );

    // =====================================================
    // Specialization
    // =====================================================

    List<Doctor> findBySpecializationAndActiveTrue(
            Specialization specialization
    );

    Page<Doctor> findBySpecializationAndActiveTrue(
            Specialization specialization,
            Pageable pageable
    );

    // =====================================================
    // Search
    // =====================================================

    @Query("""
            select d
            from Doctor d
            where d.active=true
            and lower(d.name)
            like lower(concat('%',:keyword,'%'))
            """)
    Page<Doctor> searchDoctorName(
            String keyword,
            Pageable pageable
    );

    @Query("""
            select d
            from Doctor d
            where d.active=true
            and lower(d.hospitalName)
            like lower(concat('%',:keyword,'%'))
            """)
    Page<Doctor> searchHospital(
            String keyword,
            Pageable pageable
    );

    @Query("""
            select d
            from Doctor d
            where d.active=true
            and (
                 lower(d.name)
                 like lower(concat('%',:keyword,'%'))
                 or
                 lower(d.hospitalName)
                 like lower(concat('%',:keyword,'%'))
            )
            """)
    Page<Doctor> search(
            String keyword,
            Pageable pageable
    );

    // =====================================================
    // Utility
    // =====================================================

    Optional<Doctor> findByIdAndActiveTrue(
            Long id
    );

    boolean existsByNameIgnoreCaseAndHospitalNameIgnoreCase(
            String name,
            String hospitalName
    );

    long countByActiveTrue();

    long countBySpecialization(
            Specialization specialization
    );

    List<Doctor> findAllByOrderByNameAsc();

    List<Doctor> findByActiveTrueOrderByNameAsc();

}