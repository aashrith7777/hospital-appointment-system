package com.aashrith.hospital_appointment_system.config;

import com.aashrith.hospital_appointment_system.entity.Appointment;
import com.aashrith.hospital_appointment_system.entity.Doctor;
import com.aashrith.hospital_appointment_system.enums.AppointmentStatus;
import com.aashrith.hospital_appointment_system.enums.Specialization;
import com.aashrith.hospital_appointment_system.repository.AppointmentRepository;
import com.aashrith.hospital_appointment_system.repository.DoctorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.aashrith.hospital_appointment_system.entity.User;
import com.aashrith.hospital_appointment_system.enums.Role;
import com.aashrith.hospital_appointment_system.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner loadData(
        DoctorRepository doctorRepository,
        AppointmentRepository appointmentRepository,
        UserRepository userRepository,
        PasswordEncoder passwordEncoder
){
        
        return args -> {
                if (userRepository.count() == 0) {

                        User admin = User.builder()

                                .fullName("System Administrator")

                                .email("admin@hospital.com")

                                .password(

                                        passwordEncoder.encode("Admin@123")

                                )

                                .role(Role.ROLE_ADMIN)

                                .enabled(true)

                                .accountNonExpired(true)

                                .accountNonLocked(true)

                                .credentialsNonExpired(true)

                                .build();

                        User patient = User.builder()

                                .fullName("John Patient")

                                .email("patient@hospital.com")

                                .password(

                                        passwordEncoder.encode("Patient@123")

                                )

                                .role(Role.ROLE_PATIENT)

                                .enabled(true)

                                .accountNonExpired(true)

                                .accountNonLocked(true)

                                .credentialsNonExpired(true)

                                .build();

                        userRepository.save(admin);

                        userRepository.save(patient);

                        }

            if (doctorRepository.count() > 0) {
                return;
            }

            Doctor doctor1 = Doctor.builder()
                    .name("Dr. Rajesh Kumar")
                    .specialization(Specialization.CARDIOLOGY)
                    .qualification("MBBS, MD Cardiology")
                    .experience(12)
                    .hospitalName("Apollo Hospitals - Jubilee Hills")
                    .workStart(LocalTime.of(9, 0))
                    .workEnd(LocalTime.of(17, 0))
                    .slotMinutes(30)
                    .active(true)
                    .build();

            Doctor doctor2 = Doctor.builder()
                    .name("Dr. Sneha Reddy")
                    .specialization(Specialization.NEUROLOGY)
                    .qualification("MBBS, DM Neurology")
                    .experience(10)
                    .hospitalName("Apollo Hospitals - Jubilee Hills")
                    .workStart(LocalTime.of(10, 0))
                    .workEnd(LocalTime.of(18, 0))
                    .slotMinutes(20)
                    .active(true)
                    .build();

            Doctor doctor3 = Doctor.builder()
                    .name("Dr. Arjun Sharma")
                    .specialization(Specialization.ORTHOPEDICS)
                    .qualification("MBBS, MS Orthopedics")
                    .experience(15)
                    .hospitalName("Apollo Hospitals - Jubilee Hills")
                    .workStart(LocalTime.of(8, 0))
                    .workEnd(LocalTime.of(14, 0))
                    .slotMinutes(30)
                    .active(true)
                    .build();

            Doctor doctor4 = Doctor.builder()
                    .name("Dr. Kavya Rao")
                    .specialization(Specialization.DERMATOLOGY)
                    .qualification("MBBS, MD Dermatology")
                    .experience(8)
                    .hospitalName("Apollo Hospitals - Jubilee Hills")
                    .workStart(LocalTime.of(11, 0))
                    .workEnd(LocalTime.of(19, 0))
                    .slotMinutes(15)
                    .active(true)
                    .build();

            Doctor doctor5 = Doctor.builder()
                    .name("Dr. Vivek Menon")
                    .specialization(Specialization.ONCOLOGY)
                    .qualification("MBBS, DM Oncology")
                    .experience(18)
                    .hospitalName("Apollo Hospitals - Jubilee Hills")
                    .workStart(LocalTime.of(9, 0))
                    .workEnd(LocalTime.of(16, 0))
                    .slotMinutes(45)
                    .active(true)
                    .build();

            Doctor doctor6 = Doctor.builder()
                    .name("Dr. Priya Nair")
                    .specialization(Specialization.GENERAL_MEDICINE)
                    .qualification("MBBS, MD General Medicine")
                    .experience(9)
                    .hospitalName("Apollo Hospitals - Jubilee Hills")
                    .workStart(LocalTime.of(8, 30))
                    .workEnd(LocalTime.of(15, 30))
                    .slotMinutes(30)
                    .active(true)
                    .build();

            doctorRepository.saveAll(List.of(
                    doctor1,
                    doctor2,
                    doctor3,
                    doctor4,
                    doctor5,
                    doctor6
            ));

            appointmentRepository.save(
                    Appointment.builder()
                            .doctor(doctor1)
                            .patientName("Rahul Sharma")
                            .patientEmail("rahul@gmail.com")
                            .patientPhone("9876543210")
                            .reason("Chest Pain")
                            .appointmentDate(LocalDate.now().plusDays(1))
                            .startTime(LocalTime.of(9, 0))
                            .endTime(LocalTime.of(9, 30))
                            .status(AppointmentStatus.BOOKED)
                            .build()
            );

            appointmentRepository.save(
                    Appointment.builder()
                            .doctor(doctor1)
                            .patientName("Amit Kumar")
                            .patientEmail("amit@gmail.com")
                            .patientPhone("9123456789")
                            .reason("Heart Checkup")
                            .appointmentDate(LocalDate.now().plusDays(1))
                            .startTime(LocalTime.of(10, 0))
                            .endTime(LocalTime.of(10, 30))
                            .status(AppointmentStatus.BOOKED)
                            .build()
            );

            appointmentRepository.save(
                    Appointment.builder()
                            .doctor(doctor2)
                            .patientName("Priya Singh")
                            .patientEmail("priya@gmail.com")
                            .patientPhone("9988776655")
                            .reason("Migraine")
                            .appointmentDate(LocalDate.now().plusDays(2))
                            .startTime(LocalTime.of(10, 0))
                            .endTime(LocalTime.of(10, 20))
                            .status(AppointmentStatus.BOOKED)
                            .build()
            );

            appointmentRepository.save(
                    Appointment.builder()
                            .doctor(doctor3)
                            .patientName("Rohit Verma")
                            .patientEmail("rohit@gmail.com")
                            .patientPhone("9012345678")
                            .reason("Knee Pain")
                            .appointmentDate(LocalDate.now().plusDays(3))
                            .startTime(LocalTime.of(8, 0))
                            .endTime(LocalTime.of(8, 30))
                            .status(AppointmentStatus.BOOKED)
                            .build()
            );
            appointmentRepository.save(
                Appointment.builder()
                        .doctor(doctor4)
                        .patientName("Ananya Patel")
                        .patientEmail("ananya@gmail.com")
                        .patientPhone("9876501234")
                        .reason("Skin Allergy")
                        .appointmentDate(LocalDate.now().plusDays(2))
                        .startTime(LocalTime.of(11, 0))
                        .endTime(LocalTime.of(11, 15))
                        .status(AppointmentStatus.CANCELLED)
                        .build()
        );

        appointmentRepository.save(
                Appointment.builder()
                        .doctor(doctor6)
                        .patientName("Suresh Reddy")
                        .patientEmail("suresh@gmail.com")
                        .patientPhone("9000012345")
                        .reason("General Checkup")
                        .appointmentDate(LocalDate.now())
                        .startTime(LocalTime.of(9, 0))
                        .endTime(LocalTime.of(9, 30))
                        .status(AppointmentStatus.COMPLETED)
                        .build()
        );

        };

    }

}