import { Link } from "react-router-dom";
import {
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
                            Trusted Digital Healthcare Platform
                        </span>

                        <h1 className="hero-title">
                            Book Doctor Appointments
                            <span> Anytime, Anywhere.</span>
                        </h1>

                        <p className="hero-description">
                            Find experienced specialists, explore doctor
                            profiles, check availability, and securely book
                            appointments through ApolloCare.
                        </p>

                        <div className="hero-buttons">

                            <Link
                                to="/doctors"
                                className="primary-btn"
                            >
                                <FaCalendarCheck />
                                &nbsp; Find Doctors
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

                            <div>✓ Online Appointment Booking</div>

                            <div>✓ Verified Specialists</div>

                            <div>✓ Secure Patient Records</div>

                        </div>

                    </div>

                    <div className="col-lg-6">

                        <div className="hero-image-card">

                            <img
                                src="https://images.unsplash.com/photo-1576091160550-2173dba999ef?auto=format&fit=crop&w=900&q=80"
                                alt="ApolloCare Hospital"
                            />

                            <div className="floating-card">

                                <h4>10,000+</h4>

                                <p>Happy Patients</p>

                            </div>

                        </div>

                    </div>

                </div>
            </div>
        </section>
    );
};

export default Hero;