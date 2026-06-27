import api from "./axiosConfig";

export const getDoctors = (specialization?: string) => {

    if (specialization) {
        return api.get(`/doctors?specialization=${specialization}`);
    }

    return api.get("/doctors");
};

export const getDoctorById = (id: number) =>
    api.get(`/doctors/${id}`);

export const createDoctor = (doctor: any) =>
    api.post("/doctors", doctor);

export const updateDoctor = (
    id: number,
    doctor: any
) =>
    api.put(`/doctors/${id}`, doctor);

export const deleteDoctor = (id: number) =>
    api.delete(`/doctors/${id}`);

export const getAvailableSlots = (
    doctorId: number,
    date: string
) =>
    api.get(`/doctors/${doctorId}/slots?date=${date}`);