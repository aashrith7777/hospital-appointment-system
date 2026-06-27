import { Link } from "react-router-dom";
import {
    FaCheckCircle,
    FaStar
} from "react-icons/fa";

import "./HealthPackages.css";

const packages = [

    {

        title: "Basic Health Check",

        price: "₹999",

        popular: false,

        features: [

            "General Physician Consultation",

            "Blood Test",

            "Blood Pressure Check",

            "BMI Assessment"

        ]

    },

    {

        title: "Complete Body Check",

        price: "₹2499",

        popular: true,

        features: [

            "Specialist Consultation",

            "Complete Blood Profile",

            "ECG",

            "Chest X-Ray",

            "Diabetes Screening",

            "Kidney Function Test"

        ]

    },

    {

        title: "Executive Wellness",

        price: "₹4999",

        popular: false,

        features: [

            "Senior Specialist Consultation",

            "Full Body Health Screening",

            "Cardiac Assessment",

            "Liver Profile",

            "Vitamin Screening",

            "Personal Health Report"

        ]

    }

];

const HealthPackages = () => {

    return (

        <section className="packages-section">

            <div className="container">

                <div className="section-header">

                    <span className="section-tag">

                        HEALTH PACKAGES

                    </span>

                    <h2 className="section-title">

                        Preventive Healthcare Plans

                    </h2>

                    <p className="section-subtitle">

                        Affordable health checkup packages for every stage of life.

                    </p>

                </div>

                <div className="row">

                    {

                        packages.map((item, index) => (

                            <div

                                className="col-lg-4 mb-4"

                                key={index}

                            >

                                <div

                                    className={

                                        item.popular

                                            ? "package-card featured"

                                            : "package-card"

                                    }

                                >

                                    {

                                        item.popular &&

                                        <div className="popular-badge">

                                            <FaStar />

                                            Most Popular

                                        </div>

                                    }

                                    <h3>

                                        {item.title}

                                    </h3>

                                    <h1>

                                        {item.price}

                                    </h1>

                                    <ul>

                                        {

                                            item.features.map(

                                                (feature, i) => (

                                                    <li key={i}>

                                                        <FaCheckCircle />

                                                        {feature}

                                                    </li>

                                                )

                                            )

                                        }

                                    </ul>

                                    <Link

                                        to="/doctors"

                                        className="primary-btn w-100"

                                    >

                                        Book Package

                                    </Link>

                                </div>

                            </div>

                        ))

                    }

                </div>

            </div>

        </section>

    );

};

export default HealthPackages;