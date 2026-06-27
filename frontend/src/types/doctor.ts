export interface Doctor {
    id: number;
    name: string;
    specialization: string;
    qualification: string;
    experience: number;
    hospitalName: string;
    workStart: string;
    workEnd: string;
    slotMinutes: number;
    active: boolean;
}

export interface DoctorRequest {
    name: string;
    specialization: string;
    qualification: string;
    experience: number;
    hospitalName: string;
    workStart: string;
    workEnd: string;
    slotMinutes: number;
    active: boolean;
}