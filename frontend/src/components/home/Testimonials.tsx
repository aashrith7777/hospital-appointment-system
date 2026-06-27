import {
    FaStar,
    FaQuoteLeft
} from "react-icons/fa";

import "./Testimonials.css";

const reviews = [

    {

        name: "Rahul Sharma",

        role: "Cardiology Patient",

        rating: 5,

        review:
            "Excellent doctors and a seamless appointment booking experience. The consultation was professional and the hospital staff were extremely supportive."

    },

    {

        name: "Priya Reddy",

        role: "Dermatology Patient",

        rating: 5,

        review:
            "The online booking process was very smooth. The doctor explained everything clearly and the treatment was outstanding."

    },

    {

        name: "Arjun Kumar",

        role: "Neurology Patient",

        rating: 5,

        review:
            "Modern facilities, experienced specialists and almost no waiting time. Highly recommended."

    }

];

const Testimonials = () => {

    return (

        <section className="testimonials-section">

            <div className="container">

                <div className="section-header">

                    <span className="section-tag">

                        PATIENT REVIEWS

                    </span>

                    <h2 className="section-title">

                        Trusted by Thousands

                    </h2>

                    <p className="section-subtitle">

                        Real experiences from our patients.

                    </p>

                </div>

                <div className="row">

                    {

                        reviews.map((review, index) => (

                            <div

                                key={index}

                                className="col-lg-4 mb-4"

                            >

                                <div className="testimonial-card">

                                    <FaQuoteLeft className="quote-icon" />

                                    <p>

                                        {review.review}

                                    </p>

                                    <div className="rating">

                                        {

                                            [...Array(review.rating)].map(

                                                (_, i) => (

                                                    <FaStar key={i} />

                                                )

                                            )

                                        }

                                    </div>

                                    <hr />

                                    <h5>

                                        {review.name}

                                    </h5>

                                    <span>

                                        {review.role}

                                    </span>

                                </div>

                            </div>

                        ))

                    }

                </div>

            </div>

        </section>

    );

};

export default Testimonials;