package com.aashrith.hospital_appointment_system.repository;

import com.aashrith.hospital_appointment_system.entity.Appointment;
import com.aashrith.hospital_appointment_system.entity.Doctor;
import com.aashrith.hospital_appointment_system.enums.AppointmentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface AppointmentRepository
        extends JpaRepository<Appointment, Long> {

    // ======================================================
    // Patient
    // ======================================================

    List<Appointment> findByPatientEmail(
            String patientEmail
    );
    List<Appointment> findByDoctorId(Long doctorId);
    List<Appointment> findByPatientEmailOrderByAppointmentDateDescStartTimeDesc(
            String patientEmail
    );

    // ======================================================
    // Pagination
    // ======================================================

    Page<Appointment> findAll(
            Pageable pageable
    );

    Page<Appointment> findByDoctor(
            Doctor doctor,
            Pageable pageable
    );

    Page<Appointment> findByAppointmentDate(
            LocalDate appointmentDate,
            Pageable pageable
    );

    Page<Appointment> findByStatus(
            AppointmentStatus status,
            Pageable pageable
    );

    // ======================================================
    // Search
    // ======================================================

    @Query("""
            select a
            from Appointment a
            where lower(a.patientName)
            like lower(concat('%',:keyword,'%'))
            """)
    Page<Appointment> searchPatient(
            @Param("keyword")
            String keyword,
            Pageable pageable
    );

    @Query("""
            select a
            from Appointment a
            where lower(a.doctor.name)
            like lower(concat('%',:keyword,'%'))
            """)
    Page<Appointment> searchDoctor(
            @Param("keyword")
            String keyword,
            Pageable pageable
    );

    // ======================================================
    // Doctor Schedule
    // ======================================================

    List<Appointment> findByDoctorAndAppointmentDate(
            Doctor doctor,
            LocalDate appointmentDate
    );

    List<Appointment> findByDoctorAndAppointmentDateOrderByStartTimeAsc(
            Doctor doctor,
            LocalDate appointmentDate
    );

    List<Appointment> findByDoctorAndAppointmentDateAndStatusNot(
            Doctor doctor,
            LocalDate appointmentDate,
            AppointmentStatus status
    );

    List<Appointment> findByDoctorAndAppointmentDateAndStatusNotOrderByStartTimeAsc(
            Doctor doctor,
            LocalDate appointmentDate,
            AppointmentStatus status
    );

    // ======================================================
    // Double Booking
    // ======================================================

    boolean existsByDoctorAndAppointmentDateAndStartTimeAndStatus(
            Doctor doctor,
            LocalDate appointmentDate,
            LocalTime startTime,
            AppointmentStatus status
    );

    boolean existsByDoctorAndAppointmentDateAndStartTimeAndStatusIn(
            Doctor doctor,
            LocalDate appointmentDate,
            LocalTime startTime,
            List<AppointmentStatus> statuses
    );

    // ======================================================
    // Dashboard
    // ======================================================

    List<Appointment> findAllByOrderByAppointmentDateAscStartTimeAsc();

    long countByStatus(
            AppointmentStatus status
    );

    long countByDoctor(
            Doctor doctor
    );

    long countByAppointmentDate(
            LocalDate appointmentDate
    );

    long countByAppointmentDateGreaterThanEqual(
            LocalDate appointmentDate
    );

    long countByAppointmentDateAndStatus(
            LocalDate appointmentDate,
            AppointmentStatus status
    );

    // ======================================================
    // Reports
    // ======================================================

    @Query("""
            select count(a)
            from Appointment a
            where a.doctor.id=:doctorId
            """)
    long totalAppointmentsOfDoctor(
            @Param("doctorId")
            Long doctorId
    );

    @Query("""
            select count(a)
            from Appointment a
            where a.doctor.id=:doctorId
            and a.status=:status
            """)
    long totalAppointmentsOfDoctorByStatus(
            @Param("doctorId")
            Long doctorId,
            @Param("status")
            AppointmentStatus status
    );

    // ======================================================
    // Statistics
    // ======================================================

    @Query("""
            select a.status,
                   count(a)
            from Appointment a
            group by a.status
            """)
    List<Object[]> appointmentStatusStatistics();

    @Query("""
            select a.doctor.specialization,
                   count(a)
            from Appointment a
            group by a.doctor.specialization
            """)
    List<Object[]> specializationStatistics();

    @Query("""
            select a.doctor.name,
                   count(a)
            from Appointment a
            group by a.doctor.name
            """)
    List<Object[]> doctorStatistics();

    // ======================================================
    // History
    // ======================================================

    @Query("""
            select a
            from Appointment a
            where lower(a.patientEmail)=lower(:email)
            order by a.createdAt desc
            """)
    List<Appointment> appointmentHistory(
            @Param("email")
            String email
    );

    // ======================================================
    // Schedule
    // ======================================================

    @Query("""
            select a
            from Appointment a
            where a.doctor.id=:doctorId
            and a.appointmentDate=:appointmentDate
            order by a.startTime
            """)
    List<Appointment> findDoctorSchedule(

            @Param("doctorId")
            Long doctorId,

            @Param("appointmentDate")
            LocalDate appointmentDate

    );

}