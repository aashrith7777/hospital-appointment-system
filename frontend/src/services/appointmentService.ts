import * as appointmentApi from "../api/appointmentApi";
import type {
    AppointmentRequest,
    StatusUpdateRequest
} from "../types/appointment";

export const appointmentService = {
    getAppointmentsByDoctorAndDate:(

doctorId:number,

date:string

)=>

appointmentApi.getAppointmentsByDoctorAndDate(

doctorId,

date

),
    bookAppointment: (
        appointment: AppointmentRequest
    ) =>
        appointmentApi.bookAppointment(appointment),
    getAppointmentsByDoctor:(doctorId:number)=>

appointmentApi.getAppointmentsByDoctor(doctorId),
    getAppointments: (
        patientEmail: string
    ) =>
        appointmentApi.getAppointments(patientEmail),

    cancelAppointment: (
        appointmentId: number
    ) =>
        appointmentApi.cancelAppointment(appointmentId),

    updateAppointmentStatus: (
        appointmentId: number,
        request: StatusUpdateRequest
    ) =>
        appointmentApi.updateAppointmentStatus(
            appointmentId,
            request.status
        )

};