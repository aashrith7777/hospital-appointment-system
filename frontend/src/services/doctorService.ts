import * as doctorApi from "../api/doctorApi";
import type { DoctorRequest } from "../types/doctor";

export const doctorService = {

    getDoctors: (specialization?: string) =>
        doctorApi.getDoctors(specialization),

    getDoctorById: (id: number) =>
        doctorApi.getDoctorById(id),

    createDoctor: (doctor: DoctorRequest) =>
        doctorApi.createDoctor(doctor),

    updateDoctor: (
        id: number,
        doctor: DoctorRequest
    ) =>
        doctorApi.updateDoctor(id, doctor),

    deleteDoctor: (id: number) =>
        doctorApi.deleteDoctor(id),

    getAvailableSlots: (
        doctorId: number,
        date: string
    ) =>
        doctorApi.getAvailableSlots(
            doctorId,
            date
        )

};