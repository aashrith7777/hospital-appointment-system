import { useEffect, useState } from "react";
import type { Doctor } from "../types/doctor";
import { doctorService } from "../services/doctorService";
import DoctorCard from "../components/doctor/DoctorCard";
import DoctorFilter from "../components/doctor/DoctorFilter";

const DoctorsPage = () => {

    const [doctors, setDoctors] = useState<Doctor[]>([]);
    const [specialization, setSpecialization] = useState("");
    const [loading, setLoading] = useState(true);

    const [error, setError] = useState("");

    useEffect(() => {
        loadDoctors();
    }, [specialization]);

    const loadDoctors = async () => {

    try {

        setLoading(true);

        setError("");

        const response =
            await doctorService.getDoctors(
                specialization || undefined
            );

        setDoctors(response.data);

    } catch {

        setError("Unable to load doctors.");

    } finally {

        setLoading(false);

    }

};
if (loading) {

    return (

        <div className="container py-5 text-center">

            <h4>Loading doctors...</h4>

        </div>

    );

}

if (error) {

    return (

        <div className="container py-5 text-center text-danger">

            {error}

        </div>

    );

}

    return (

        <div className="container py-5">

            <div className="text-center mb-5">

    <span className="section-tag">

        OUR SPECIALISTS

    </span>

    <h2 className="section-title">

        Find the Right Specialist

    </h2>

    <p className="section-subtitle">

        Experienced consultants across multiple specialties with convenient online appointment booking.

    </p>

</div>
            
            <div className="d-flex justify-content-center mb-5">

    <DoctorFilter

        specialization={specialization}

        setSpecialization={setSpecialization}

    />

</div>
            {
    doctors.length === 0 && (

        <div className="alert alert-info mt-4">

            No doctors found.

        </div>

    )
}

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