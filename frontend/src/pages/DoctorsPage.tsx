import { useEffect, useState } from "react";
import type { Doctor } from "../types/doctor";
import { doctorService } from "../services/doctorService";
import DoctorCard from "../components/doctor/DoctorCard";
import DoctorFilter from "../components/doctor/DoctorFilter";

const DoctorsPage = () => {

    const [doctors, setDoctors] = useState<Doctor[]>([]);
    const [specialization, setSpecialization] = useState("");

    useEffect(() => {
        loadDoctors();
    }, [specialization]);

    const loadDoctors = async () => {

        try {

            const response =
                await doctorService.getDoctors(
                    specialization || undefined
                );

            setDoctors(response.data);

        } catch (error) {

            console.error(error);

        }

    };

    return (

        <div className="container py-5">

            <h2 className="fw-bold mb-4">

                Find Doctors

            </h2>

            <DoctorFilter

                specialization={specialization}

                setSpecialization={setSpecialization}

            />

            <div className="row mt-4">

                {

                    doctors.map((doctor) => (

                        <div
                            className="col-lg-4 mb-4"
                            key={doctor.id}
                        >

                            <DoctorCard doctor={doctor} />

                        </div>

                    ))

                }

            </div>

        </div>

    );

};

export default DoctorsPage;