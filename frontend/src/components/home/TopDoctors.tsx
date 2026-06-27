import { useEffect, useState } from "react";

import type { Doctor } from "../../types/doctor";
import { doctorService } from "../../services/doctorService";

import DoctorCard from "../doctor/DoctorCard";

import "./TopDoctors.css";

const TopDoctors = () => {

    const [doctors, setDoctors] = useState<Doctor[]>([]);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        loadDoctors();
    }, []);

    const loadDoctors = async () => {

        try {

            const response = await doctorService.getDoctors();

            setDoctors(response.data.slice(0, 4));

        } catch (error) {

            console.error("Failed to load doctors", error);

        } finally {

            setLoading(false);

        }

    };

    return (

        <section className="top-doctors">

            <div className="container">

                <div className="section-header">

                    <span className="section-tag">
                        OUR SPECIALISTS
                    </span>

                    <h2 className="section-title">
                        Meet Our Expert Doctors
                    </h2>

                    <p className="section-subtitle">
                        Experienced specialists committed to providing
                        world-class healthcare services.
                    </p>

                </div>

                {loading ? (

                    <div className="text-center py-5">
                        <h4>Loading doctors...</h4>
                    </div>

                ) : (

                    <div className="row">

                        {doctors.map((doctor) => (

                            <div
                                key={doctor.id}
                                className="col-lg-3 col-md-6 mb-4"
                            >

                                <DoctorCard doctor={doctor} />

                            </div>

                        ))}

                    </div>

                )}

            </div>

        </section>

    );

};

export default TopDoctors;