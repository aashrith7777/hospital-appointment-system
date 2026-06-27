import {
    FaFacebookF,
    FaInstagram,
    FaLinkedinIn,
    FaTwitter
} from "react-icons/fa";

import "./Footer.css";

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

                            <a href="#">

                                <FaFacebookF />

                            </a>

                            <a href="#">

                                <FaInstagram />

                            </a>

                            <a href="#">

                                <FaTwitter />

                            </a>

                            <a href="#">

                                <FaLinkedinIn />

                            </a>

                        </div>

                    </div>

                    <div className="col-lg-2 col-md-4">

                        <h5>

                            Quick Links

                        </h5>

                        <ul>

                            <li>Home</li>

                            <li>Doctors</li>

                            <li>Appointments</li>

                            <li>Contact</li>

                        </ul>

                    </div>

                    <div className="col-lg-3 col-md-4">

                        <h5>

                            Departments

                        </h5>

                        <ul>

                            <li>Cardiology</li>

                            <li>Neurology</li>

                            <li>Orthopedics</li>

                            <li>Dermatology</li>

                        </ul>

                    </div>

                    <div className="col-lg-3 col-md-4">

                        <h5>

                            Contact

                        </h5>

                        <ul>

                            <li>

                                📍 Hyderabad, India

                            </li>

                            <li>

                                📞 +91 9876543210

                            </li>

                            <li>

                                ✉ support@apollocare.com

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