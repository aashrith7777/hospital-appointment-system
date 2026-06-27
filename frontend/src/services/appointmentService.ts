import * as appointmentApi from "../api/appointmentApi";
import type {
    AppointmentRequest,
    StatusUpdateRequest
} from "../types/appointment";

export const appointmentService = {

    bookAppointment: (
        appointment: AppointmentRequest
    ) =>
        appointmentApi.bookAppointment(appointment),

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