package com.aashrith.hospital_appointment_system.entity;

import com.aashrith.hospital_appointment_system.enums.AppointmentStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(
        name = "appointments",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_doctor_date_starttime",
                        columnNames = {
                                "doctor_id",
                                "appointment_date",
                                "start_time"
                        }
                )
        },
        indexes = {
                @Index(
                        name = "idx_patient_email",
                        columnList = "patient_email"
                ),
                @Index(
                        name = "idx_doctor_date",
                        columnList = "doctor_id,appointment_date"
                ),
                @Index(
                        name = "idx_status",
                        columnList = "status"
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "doctor_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_appointment_doctor")
    )
    private Doctor doctor;

    @NotBlank
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String patientName;

    @Email
    @NotBlank
    @Size(max = 150)
    @Column(nullable = false, length = 150)
    private String patientEmail;

    @NotBlank
    @Size(max = 20)
    @Column(nullable = false, length = 20)
    private String patientPhone;

    @Size(max = 500)
    @Column(length = 500)
    private String reason;

    @Column(nullable = false)
    private LocalDate appointmentDate;

    @Column(nullable = false)
    private LocalTime startTime;

    @Column(nullable = false)
    private LocalTime endTime;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private AppointmentStatus status;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void onCreate() {

        if (createdAt == null) {

            createdAt = LocalDateTime.now();

        }

    }

}