import {
    FaAmbulance,
    FaHeartbeat,
    FaHospital,
    FaUserMd
} from "react-icons/fa";

import "./WhyChooseUs.css";

const features = [

    {

        icon: <FaUserMd />,

        title: "Expert Specialists",

        description:
            "Highly qualified doctors with years of clinical experience."

    },

    {

        icon: <FaHospital />,

        title: "Modern Facilities",

        description:
            "Advanced medical equipment and world-class infrastructure."

    },

    {

        icon: <FaHeartbeat />,

        title: "Quality Care",

        description:
            "Personalized treatment plans focused on patient well-being."

    },

    {

        icon: <FaAmbulance />,

        title: "24×7 Emergency",

        description:
            "Emergency medical support available round the clock."

    }

];

const WhyChooseUs = () => {

    return (

        <section className="why-section">

            <div className="container">

                <div className="section-header">

                    <span className="section-tag">

                        WHY APOLLOCARE

                    </span>

                    <h2 className="section-title">

                        Healthcare You Can Trust

                    </h2>

                    <p className="section-subtitle">

                        We combine expert doctors, modern technology,
                        and compassionate care to deliver the best
                        healthcare experience.

                    </p>

                </div>

                <div className="row">

                    {

                        features.map((feature, index) => (

                            <div

                                key={index}

                                className="col-lg-3 col-md-6 mb-4"

                            >

                                <div className="feature-card">

                                    <div className="feature-icon">

                                        {feature.icon}

                                    </div>

                                    <h4>

                                        {feature.title}

                                    </h4>

                                    <p>

                                        {feature.description}

                                    </p>

                                </div>

                            </div>

                        ))

                    }

                </div>

            </div>

        </section>

    );

};

export default WhyChooseUs;