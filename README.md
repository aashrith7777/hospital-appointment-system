# Hospital Appointment Scheduling System

A production-oriented full-stack Hospital Appointment Scheduling System built using Spring Boot, React, JWT Authentication, and MySQL.

## Features

### Authentication

* JWT Authentication
* Role-Based Authorization (Admin & Patient)
* Secure Password Encryption using BCrypt

### Doctor Management

* Add Doctor
* Update Doctor
* Delete Doctor (Soft Delete)
* View Doctors
* Search by Specialization

### Appointment Management

* Book Appointment
* Cancel Appointment
* Update Appointment Status
* View Patient Appointments
* Doctor Slot Generation
* Double Booking Prevention

### Validation

* Working Hours Validation
* Slot Alignment Validation
* Past Date Validation
* Appointment Lifecycle Validation

### Tech Stack

#### Backend

* Java 21
* Spring Boot
* Spring Security
* Spring Data JPA
* Hibernate
* JWT
* Maven

#### Frontend

* React
* Vite
* Tailwind CSS
* Axios

#### Database

* MySQL

#### Documentation

* Swagger OpenAPI

## Project Structure

```
hospitalAppointmentSystem/
├── backend/
├── frontend/
├── docs/
├── screenshots/
└── README.md
```

## Backend Setup

```bash
cd backend
./mvnw spring-boot:run
```

Swagger:

```
http://localhost:8080/swagger-ui/index.html
```

## Frontend Setup

```bash
cd frontend
npm install
npm run dev
```

## API Highlights

* Authentication
* Doctor Management
* Appointment Management
* Dashboard APIs
* Report APIs

## Project Highlights

* JWT Authentication
* Clean Architecture
* Layered Design
* DTO Pattern
* Global Exception Handling
* Validation Layer
* Appointment Lifecycle Management
* Double Booking Prevention
* RESTful APIs

## Author

Aashrith
