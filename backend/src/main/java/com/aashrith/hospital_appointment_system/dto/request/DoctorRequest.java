package com.aashrith.hospital_appointment_system.dto.request;

import com.aashrith.hospital_appointment_system.enums.Specialization;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoctorRequest {

    @NotBlank(message = "Doctor name is required")
    private String name;

    @NotNull(message = "Specialization is required")
    private Specialization specialization;

    @NotBlank(message = "Qualification is required")
    private String qualification;

    @Min(value = 0, message = "Experience cannot be negative")
    private Integer experience;

    @NotBlank(message = "Hospital name is required")
    private String hospitalName;

    @NotNull
    private LocalTime workStart;

    @NotNull
    private LocalTime workEnd;

    @Min(value = 5, message = "Slot duration should be at least 5 minutes")
    private Integer slotMinutes;

    private Boolean active;

}
