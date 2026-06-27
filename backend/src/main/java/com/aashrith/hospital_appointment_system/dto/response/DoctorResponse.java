package com.aashrith.hospital_appointment_system.dto.response;

import com.aashrith.hospital_appointment_system.enums.Specialization;
import lombok.*;

import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoctorResponse {

    private Long id;

    private String name;

    private Specialization specialization;

    private String qualification;

    private Integer experience;

    private String hospitalName;

    private LocalTime workStart;

    private LocalTime workEnd;

    private Integer slotMinutes;

    private Boolean active;

}