package com.aashrith.hospital_appointment_system.controller;

import com.aashrith.hospital_appointment_system.dto.request.LoginRequest;
import com.aashrith.hospital_appointment_system.dto.request.RegisterRequest;
import com.aashrith.hospital_appointment_system.dto.response.AuthenticationResponse;
import com.aashrith.hospital_appointment_system.service.AuthenticationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthenticationService authenticationService;

    @PostMapping("/register")
    public ResponseEntity<AuthenticationResponse> register(

            @Valid
            @RequestBody
            RegisterRequest request

    ) {

        AuthenticationResponse response =
                authenticationService.register(request);

        return ResponseEntity

                .status(HttpStatus.CREATED)

                .body(response);

    }

    @PostMapping("/login")
    public ResponseEntity<AuthenticationResponse> login(

            @Valid
            @RequestBody
            LoginRequest request

    ) {

        AuthenticationResponse response =
                authenticationService.login(request);

        return ResponseEntity.ok(response);

    }

}