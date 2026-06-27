package com.aashrith.hospital_appointment_system.dto.request;

import com.aashrith.hospital_appointment_system.enums.AppointmentStatus;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StatusUpdateRequest {

    @NotNull
    private AppointmentStatus status;

}