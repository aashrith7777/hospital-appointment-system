# Hospital Appointment Scheduling System

A full-stack Hospital Appointment Scheduling System built using **Spring Boot 3**, **Java 21**, **React 18 (Vite + TypeScript)** and **H2 Database**.

This project was developed as a take-home assignment to demonstrate backend API development, RESTful architecture, slot generation, appointment scheduling, and a modern React frontend.

---

# Project Objective

The objective of this application is to allow patients to:

* Search doctors by specialization
* View available appointment slots
* Book appointments
* View appointment history
* Cancel appointments

Staff can:

* Manage doctors
* Manage appointments
* Update appointment lifecycle
* View appointments by patient email
* View appointments by doctor and date

The main focus of the assignment is implementing **dynamic slot generation**, **double-booking prevention**, and **appointment lifecycle validation**.

---

# Technologies Used

## Backend

* Java 21
* Spring Boot 3
* Spring Web
* Spring Data JPA
* Spring Security
* Bean Validation
* JWT Authentication
* H2 Database
* Maven
* Swagger / OpenAPI

## Frontend

* React 18
* TypeScript
* Vite
* Axios
* React Router DOM
* Bootstrap 5
* React Toastify

---

# Features

## Patient

* User Registration
* Secure Login
* JWT Authentication
* Browse Doctors
* Filter Doctors by Specialization
* View Doctor Details
* Dynamic Slot Selection
* Book Appointment
* View My Appointments
* Cancel Appointment

## Admin

* Secure Login
* Dashboard
* Add Doctor
* Update Doctor
* Delete Doctor
* View Patient Appointments
* Search by Patient Email
* Search Doctor Schedule
* Update Appointment Status

---

# Functional Requirements Covered

| Requirement                          | Status |
| ------------------------------------ | ------ |
| List doctors                         | ✅      |
| Filter doctors by specialization     | ✅      |
| Show available slots                 | ✅      |
| Book appointment                     | ✅      |
| Cancel appointment                   | ✅      |
| List patient appointments            | ✅      |
| Search appointments by patient email | ✅      |
| Update appointment lifecycle         | ✅      |
| Create doctor                        | ✅      |
| Update doctor                        | ✅      |
| Delete doctor                        | ✅      |
| Dynamic slot generation              | ✅      |
| Double booking prevention            | ✅      |
| Validation                           | ✅      |
| REST APIs                            | ✅      |

---

# Core Logic

## Dynamic Slot Generation

Each doctor has configurable:

* Working start time
* Working end time
* Slot duration

Available slots are generated dynamically based on these values.

Already booked slots are removed before sending the response.

---

## Double Booking Prevention

The backend validates every booking request.

If another active appointment already exists for the selected doctor, date and time, booking is rejected with

HTTP 409 Conflict.

Double booking cannot occur even if multiple requests reach the server.

---

## Appointment Lifecycle

Supported lifecycle

BOOKED

↓

COMPLETED

or

↓

CANCELLED

or

↓

NO_SHOW

Illegal status transitions are rejected with

HTTP 400 Bad Request.

---

# Validation

The application validates

* Required fields
* Email format
* Phone number
* Working hours
* Slot alignment
* Past dates
* Invalid appointment status
* Invalid request body

Validation failures return HTTP 400 with meaningful error messages.

---

# Exception Handling

Global exception handling is implemented using `@RestControllerAdvice`.

Handled exceptions include:

* DoctorNotFoundException
* AppointmentNotFoundException
* SlotAlreadyBookedException
* InvalidSlotException
* InvalidStatusTransitionException
* ValidationException
* BadCredentialsException
* JwtException
* IllegalArgumentException
* DataIntegrityViolationException
* Generic Exception

---

# Security

Implemented using Spring Security and JWT.

Features include

* JWT Authentication
* BCrypt Password Encryption
* Role Based Authorization
* Protected Routes
* Authentication Interceptor
* Unauthorized Request Handling

Roles

* ADMIN
* PATIENT

---

# Database

Database used

H2 File Database

Main tables

## Users

* id
* fullName
* email
* password
* role

## Doctors

* id
* name
* specialization
* qualification
* experience
* hospitalName
* workStart
* workEnd
* slotMinutes
* active

## Appointments

* id
* doctor
* patientName
* patientEmail
* patientPhone
* reason
* appointmentDate
* startTime
* endTime
* status
* createdAt

---

# REST APIs

## Authentication

* POST /api/auth/register
* POST /api/auth/login

## Doctors

* GET /api/doctors
* GET /api/doctors/{id}
* GET /api/doctors/{id}/slots
* POST /api/doctors
* PUT /api/doctors/{id}
* DELETE /api/doctors/{id}

## Appointments

* POST /api/appointments
* GET /api/appointments
* POST /api/appointments/{id}/cancel
* PATCH /api/appointments/{id}/status
* GET /api/appointments/history
* GET /api/appointments/doctor/{doctorId}/date

Swagger UI is available for testing all APIs.

---

# Project Structure

```
HospitalAppointmentSystem

backend/
    controller/
    service/
    repository/
    entity/
    dto/
    security/
    config/
    exception/
    resources/

frontend/
    api/
    components/
    context/
    hooks/
    pages/
    router/
    routes/
    services/
    types/
```

---

# Screenshots

Screenshots are available in the **screenshots/** folder.

Included screenshots

* Home Page
* Login
* Register
* Doctors Page
* Available Slots
* Book Appointment
* My Appointments
* Admin Dashboard
* Manage Doctors
* Add Doctor
* Edit Doctor
* Manage Appointments
* H2 Database
* Swagger UI

---

# Prerequisites

Install

* Java 21
* Maven
* Node.js
* npm
* Git

---

# Backend Setup

```
cd backend

mvn clean install

mvn spring-boot:run
```

Backend

```
http://localhost:8080
```

Swagger UI

```
http://localhost:8080/swagger-ui/index.html
```

H2 Console

```
http://localhost:8080/h2-console
```

---

# Frontend Setup

```
cd frontend

npm install

npm run dev
```

Frontend

```
http://localhost:5173
```

---

## WAR Deployment

The project is configured using Maven and can be packaged as a WAR by setting the packaging type to `war` in the `pom.xml`.

To build the application:

```bash
cd backend
mvn clean package
```

The generated build artifact will be created in the `target/` directory.

The application has been developed and tested primarily using the embedded Spring Boot server (`mvn spring-boot:run`). Deployment to an external Apache Tomcat 11 server can be performed after completing the standard Spring Boot WAR configuration (`SpringBootServletInitializer` and Tomcat configuration).


# Seed Data

The application initializes sample data on startup for demonstration purposes, including:

* Sample doctors from multiple specializations
* Sample appointments
* Default administrator account

New users can also register through the application and are stored in the configured H2 file database.

---

# HTTP Status Codes

* 200 OK
* 201 Created
* 400 Bad Request
* 401 Unauthorized
* 403 Forbidden
* 404 Not Found
* 409 Conflict
* 500 Internal Server Error

---

# Assumptions

* Working hours are configured individually for each doctor.
* Slot duration is configurable per doctor.
* One doctor cannot have multiple active appointments in the same slot.
* Appointment status follows a fixed lifecycle.
* JWT authentication is required for protected endpoints.
* H2 file database is used for local persistence during development.

---

# Future Improvements

Given additional time, I would consider adding:

* Complete and verify deployment on Apache Tomcat 11
* Add CI/CD pipeline for automated build and deployment
* Appointment rescheduling UI
* Dashboard analytics and charts
* Pagination
* Email notifications
* SMS reminders
* Docker support
* Unit tests for slot generation
* Unit tests for appointment lifecycle validation
* Refresh token support
* Audit logging

---

# Assignment Notes

The application focuses on the key evaluation criteria specified in the assignment:

* Dynamic slot generation
* Server-side double booking prevention
* Enum-based appointment lifecycle
* Validation and proper HTTP status codes
* Layered backend architecture
* Responsive React frontend
* Deployable Spring Boot WAR
* RESTful API design

---

# Author

Developed by **Aashrith** as part of a Full Stack Java take-home assignment.
