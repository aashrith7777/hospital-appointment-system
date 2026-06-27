export interface Appointment {
    id: number;
    doctorName: string;
    specialization: string;
    patientName: string;
    patientEmail: string;
    patientPhone: string;
    reason: string;
    appointmentDate: string;
    startTime: string;
    endTime: string;
    status: string;
}

export interface AppointmentRequest {
    doctorId: number;
    patientName: string;
    patientEmail: string;
    patientPhone: string;
    reason: string;
    appointmentDate: string;
    startTime: string;
}

export interface StatusUpdateRequest {
    status: string;
}