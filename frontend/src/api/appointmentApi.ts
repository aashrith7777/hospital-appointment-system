import api from "./axios";
import type { AppointmentRequest } from "../types/appointment";

export const bookAppointment = (
    appointment: AppointmentRequest
) =>
    api.post("/appointments", appointment);

export const getAppointments = (
    patientEmail: string
) =>
    api.get(
        `/appointments?patientEmail=${patientEmail}`
    );
export const getAppointmentsByDoctorAndDate = (

    doctorId:number,

    date:string

)=>

api.get(

`/appointments/doctor/${doctorId}/date?date=${date}`

);
export const getAppointmentsByDoctor = (

    doctorId:number

)=>

api.get(

`/appointments/doctor/${doctorId}`

);
export const cancelAppointment = (
    appointmentId: number
) =>
    api.post(
        `/appointments/${appointmentId}/cancel`
    );

export const updateAppointmentStatus = (
    appointmentId: number,
    status: string
) =>
    api.patch(
        `/appointments/${appointmentId}/status`,
        {
            status
        }
    );