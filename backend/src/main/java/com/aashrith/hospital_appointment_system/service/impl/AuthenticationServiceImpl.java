package com.aashrith.hospital_appointment_system.service.impl;

import com.aashrith.hospital_appointment_system.dto.request.LoginRequest;
import com.aashrith.hospital_appointment_system.dto.request.RegisterRequest;
import com.aashrith.hospital_appointment_system.dto.response.AuthenticationResponse;
import com.aashrith.hospital_appointment_system.entity.User;
import com.aashrith.hospital_appointment_system.repository.UserRepository;
import com.aashrith.hospital_appointment_system.security.JwtService;
import com.aashrith.hospital_appointment_system.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl
        implements AuthenticationService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;

    private final AuthenticationManager authenticationManager;

    @Override
    public AuthenticationResponse register(
            RegisterRequest request
    ) {

        if (userRepository.existsByEmail(request.getEmail())) {

            throw new IllegalArgumentException(
                    "Email already exists."
            );

        }

        User user = User.builder()

                .fullName(
                        request.getFullName().trim()
                )

                .email(
                        request.getEmail().trim().toLowerCase()
                )

                .password(
                        passwordEncoder.encode(
                                request.getPassword()
                        )
                )

                .role(
                        request.getRole()
                )

                .enabled(true)

                .accountNonExpired(true)

                .accountNonLocked(true)

                .credentialsNonExpired(true)

                .build();

        userRepository.save(user);

        String token = jwtService.generateToken(

                new com.aashrith.hospital_appointment_system.security.UserPrincipal(
                        user
                )

        );

        return AuthenticationResponse.builder()

                .token(token)

                .type("Bearer")

                .userId(user.getId())

                .fullName(user.getFullName())

                .email(user.getEmail())

                .role(user.getRole())

                .build();

    }

    @Override
    public AuthenticationResponse login(
            LoginRequest request
    ) {

        authenticationManager.authenticate(

                new UsernamePasswordAuthenticationToken(

                        request.getEmail(),

                        request.getPassword()

                )

        );

        User user = userRepository

                .findByEmail(request.getEmail())

                .orElseThrow(() ->

                        new IllegalArgumentException(
                                "Invalid credentials."
                        )

                );

        String token = jwtService.generateToken(

                new com.aashrith.hospital_appointment_system.security.UserPrincipal(
                        user
                )

        );

        return AuthenticationResponse.builder()

                .token(token)

                .type("Bearer")

                .userId(user.getId())

                .fullName(user.getFullName())

                .email(user.getEmail())

                .role(user.getRole())

                .build();

    }

}