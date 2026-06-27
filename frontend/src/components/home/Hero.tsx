import { Link } from "react-router-dom";
import "./Hero.css";
import {
    FaArrowRight,
    FaCalendarCheck,
    FaPhoneAlt
} from "react-icons/fa";

import "./Hero.css";

const Hero = () => {

    return (

        <section className="hero">

            <div className="container">

                <div className="row align-items-center">

                    <div className="col-lg-6">

                        <span className="hero-badge">

                            Trusted Healthcare Platform

                        </span>

                        <h1 className="hero-title">

                            Your Health

                            <span> Our Priority.</span>

                        </h1>

                        <p className="hero-description">

                            Book appointments with experienced specialists,
                            access quality healthcare, and manage your
                            medical visits from one secure platform.

                        </p>

                        <div className="hero-buttons">

                            <Link
                                to="/doctors"
                                className="primary-btn"
                            >

                                <FaCalendarCheck />

                                &nbsp; Book Appointment

                            </Link>

                            <a
                                href="tel:+919876543210"
                                className="secondary-btn"
                            >

                                <FaPhoneAlt />

                                &nbsp; Emergency

                            </a>

                        </div>

                        <div className="hero-features">

                            <div>

                                ✓ 24×7 Emergency

                            </div>

                            <div>

                                ✓ Expert Doctors

                            </div>

                            <div>

                                ✓ Online Consultation

                            </div>

                        </div>

                    </div>

                    <div className="col-lg-6">

                        <div className="hero-image-card">

                            <img

                                src="https://images.unsplash.com/photo-1576091160550-2173dba999ef?auto=format&fit=crop&w=900&q=80"

                                alt="Hospital"

                            />

                            <div className="floating-card">

                                <h4>

                                    10,000+

                                </h4>

                                <p>

                                    Happy Patients

                                </p>

                            </div>

                        </div>

                    </div>

                </div>

            </div>

        </section>

    );

};

export default Hero;