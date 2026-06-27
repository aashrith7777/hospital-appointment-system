import { FaAmbulance, FaPhoneAlt } from "react-icons/fa";
import "./EmergencyBanner.css";

const EmergencyBanner = () => {

    return (

        <section className="emergency-banner">

            <div className="container">

                <div className="row align-items-center">

                    <div className="col-lg-8">

                        <div className="d-flex align-items-center">

                            <div className="emergency-icon">

                                <FaAmbulance />

                            </div>

                            <div>

                                <h2>

                                    24×7 Emergency Medical Services

                                </h2>

                                <p>

                                    Our emergency department is available around the clock with experienced specialists and advanced medical equipment.

                                </p>

                            </div>

                        </div>

                    </div>

                    <div className="col-lg-4 text-lg-end mt-4 mt-lg-0">

                        <a

                            href="tel:+919876543210"

                            className="primary-btn"

                        >

                            <FaPhoneAlt />

                            &nbsp; Call Emergency

                        </a>

                    </div>

                </div>

            </div>

        </section>

    );

};

export default EmergencyBanner;