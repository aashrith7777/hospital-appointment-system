import api from "./axiosConfig";

export const bookAppointment = (appointment: any) =>
    api.post("/appointments", appointment);

export const getAppointments = (
    patientEmail: string
) =>
    api.get(
        `/appointments?patientEmail=${patientEmail}`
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