import {
    FaFacebookF,
    FaInstagram,
    FaLinkedinIn,
    FaTwitter
} from "react-icons/fa";

import "./Footer.css";
import { Link } from "react-router-dom";

const Footer = () => {

    return (

        <footer className="footer">

            <div className="container">

                <div className="row">

                    <div className="col-lg-4 mb-4">

                        <h3 className="footer-logo">

                            ApolloCare

                        </h3>

                        <p>

                            Delivering trusted healthcare with
                            experienced doctors, advanced technology,
                            and seamless online appointment booking.

                        </p>

                        <div className="social-icons">

                            <a
    href="https://facebook.com"
    target="_blank"
    rel="noreferrer"
>
    <FaFacebookF />
</a>

<a
    href="https://instagram.com"
    target="_blank"
    rel="noreferrer"
>
    <FaInstagram />
</a>

<a
    href="https://twitter.com"
    target="_blank"
    rel="noreferrer"
>
    <FaTwitter />
</a>

<a
    href="https://linkedin.com"
    target="_blank"
    rel="noreferrer"
>
    <FaLinkedinIn />
</a>

                        </div>

                    </div>

                    <div className="col-lg-2 col-md-4">

                        <h5>Quick Links</h5>

<ul className="footer-links">

    <li>
        <Link to="/">Home</Link>
    </li>

    <li>
        <Link to="/doctors">Doctors</Link>
    </li>

    <li>
        <Link to="/about">About Us</Link>
    </li>

    <li>
        <Link to="/contact">Contact</Link>
    </li>

    <li>
        <Link to="/faq">FAQ</Link>
    </li>

</ul>

                    </div>

                    <div className="col-lg-3 col-md-4">

                        <h5>Departments</h5>

<ul className="footer-links">

    <li>
        <Link to="/doctors?specialization=CARDIOLOGY">
            Cardiology
        </Link>
    </li>

    <li>
        <Link to="/doctors?specialization=NEUROLOGY">
            Neurology
        </Link>
    </li>

    <li>
        <Link to="/doctors?specialization=ORTHOPEDICS">
            Orthopedics
        </Link>
    </li>

    <li>
        <Link to="/doctors?specialization=DERMATOLOGY">
            Dermatology
        </Link>
    </li>

    <li>
        <Link to="/doctors?specialization=GENERAL_MEDICINE">
            General Medicine
        </Link>
    </li>

    <li>
        <Link to="/doctors?specialization=ONCOLOGY">
            Oncology
        </Link>
    </li>

</ul>

                    </div>

                    <div className="col-lg-3 col-md-4">

                        <h5>Contact</h5>

<ul className="footer-links">

    <li>📍 Hyderabad, Telangana, India</li>

    <li>
        <a href="tel:+919876543210">
            📞 +91 9876543210
        </a>
    </li>

    <li>
        <a href="mailto:support@apollocare.com">
            ✉ support@apollocare.com
        </a>
    </li>

</ul>

                    </div>

                </div>

                <hr />

                <div className="copyright">

                    © 2026 ApolloCare Hospital.
                    All Rights Reserved.

                </div>

            </div>

        </footer>

    );

};

export default Footer;