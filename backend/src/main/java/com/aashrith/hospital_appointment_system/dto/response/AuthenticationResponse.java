package com.aashrith.hospital_appointment_system.dto.response;

import com.aashrith.hospital_appointment_system.enums.Role;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthenticationResponse {

    private String token;

    private String type;

    private Long userId;

    private String fullName;

    private String email;

    private Role role;

}