package com.aashrith.hospital_appointment_system.entity;

import com.aashrith.hospital_appointment_system.enums.Specialization;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(
        name = "doctors",
        indexes = {
                @Index(
                        name = "idx_specialization",
                        columnList = "specialization"
                ),
                @Index(
                        name = "idx_active",
                        columnList = "active"
                ),
                @Index(
                        name = "idx_specialization_active",
                        columnList = "specialization,active"
                )
        },
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_doctor_hospital",
                        columnNames = {
                                "name",
                                "hospital_name"
                        }
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String name;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private Specialization specialization;

    @NotBlank
    @Size(max = 150)
    @Column(nullable = false, length = 150)
    private String qualification;

    @NotNull
    @Min(0)
    @Max(60)
    @Column(nullable = false)
    private Integer experience;

    @NotBlank
    @Size(max = 150)
    @Column(name = "hospital_name", nullable = false, length = 150)
    private String hospitalName;

    @NotNull
    @Column(nullable = false)
    private LocalTime workStart;

    @NotNull
    @Column(nullable = false)
    private LocalTime workEnd;

    @NotNull
    @Min(5)
    @Max(120)
    @Column(nullable = false)
    private Integer slotMinutes;

    @Column(nullable = false)
    @Builder.Default
    private Boolean active = true;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    public void onCreate() {

        LocalDateTime now = LocalDateTime.now();

        createdAt = now;

        updatedAt = now;

    }

    @PreUpdate
    public void onUpdate() {

        updatedAt = LocalDateTime.now();

    }

}