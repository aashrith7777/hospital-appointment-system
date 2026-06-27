import { useEffect, useState } from "react";
import { Link } from "react-router-dom";

import type { Doctor } from "../../types/doctor";
import { doctorService } from "../../services/doctorService";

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

        }

        catch (error) {

            console.error(error);

        }

        finally {

            setLoading(false);

        }

    };

    if (loading) {

        return (

            <section className="container py-5">

                <div className="text-center">

                    <h2>Loading Doctors...</h2>

                </div>

            </section>

        );

    }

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

                        Experienced specialists dedicated to providing world-class healthcare.

                    </p>

                </div>

                <div className="row">

                    {

                        doctors.map((doctor) => (

                            <div

                                key={doctor.id}

                                className="col-lg-3 col-md-6 mb-4"

                            >

                                <div className="doctor-card">

                                    <div className="doctor-image">

                                        <img

                                            src={`https://ui-avatars.com/api/?name=${doctor.name}&background=005BAC&color=fff&size=512`}

                                            alt={doctor.name}

                                        />

                                        <span className="available">

                                            Available

                                        </span>

                                    </div>

                                    <div className="doctor-content">

                                        <h4>

                                            {doctor.name}

                                        </h4>

                                        <p className="specialization">

                                            {doctor.specialization}

                                        </p>

                                        <p>

                                            {doctor.qualification}

                                        </p>

                                        <div className="experience">

                                            {doctor.experience} Years Experience

                                        </div>

                                        <div className="doctor-buttons">

                                            <Link

                                                to={`/doctor/${doctor.id}`}

                                                className="secondary-btn"

                                            >

                                                View Profile

                                            </Link>

                                        </div>

                                    </div>

                                </div>

                            </div>

                        ))

                    }

                </div>

            </div>

        </section>

    );

};

export default TopDoctors;