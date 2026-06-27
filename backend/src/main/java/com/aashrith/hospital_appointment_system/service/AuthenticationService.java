package com.aashrith.hospital_appointment_system.service;

import com.aashrith.hospital_appointment_system.dto.request.LoginRequest;
import com.aashrith.hospital_appointment_system.dto.request.RegisterRequest;
import com.aashrith.hospital_appointment_system.dto.response.AuthenticationResponse;

public interface AuthenticationService {

    AuthenticationResponse register(
            RegisterRequest request
    );

    AuthenticationResponse login(
            LoginRequest request
    );

}