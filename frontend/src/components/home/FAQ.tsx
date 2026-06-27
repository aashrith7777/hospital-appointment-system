import "./FAQ.css";

const FAQ = () => {

    return (

        <section className="faq-section">

            <div className="container">

                <div className="section-header">

                    <span className="section-tag">

                        FAQs

                    </span>

                    <h2 className="section-title">

                        Frequently Asked Questions

                    </h2>

                </div>

                <div className="accordion" id="faqAccordion">

                    <div className="accordion-item">

                        <h2 className="accordion-header">

                            <button
                                className="accordion-button"
                                type="button"
                                data-bs-toggle="collapse"
                                data-bs-target="#faq1"
                            >

                                How do I book an appointment?

                            </button>

                        </h2>

                        <div
                            id="faq1"
                            className="accordion-collapse collapse show"
                            data-bs-parent="#faqAccordion"
                        >

                            <div className="accordion-body">

                                Select a doctor, choose an available date and time slot, fill in your details, and confirm the appointment.

                            </div>

                        </div>

                    </div>

                    <div className="accordion-item">

                        <h2 className="accordion-header">

                            <button
                                className="accordion-button collapsed"
                                type="button"
                                data-bs-toggle="collapse"
                                data-bs-target="#faq2"
                            >

                                Can I cancel my appointment?

                            </button>

                        </h2>

                        <div
                            id="faq2"
                            className="accordion-collapse collapse"
                            data-bs-parent="#faqAccordion"
                        >

                            <div className="accordion-body">

                                Yes. Patients can cancel appointments before the scheduled consultation time.

                            </div>

                        </div>

                    </div>

                    <div className="accordion-item">

                        <h2 className="accordion-header">

                            <button
                                className="accordion-button collapsed"
                                type="button"
                                data-bs-toggle="collapse"
                                data-bs-target="#faq3"
                            >

                                Is online consultation available?

                            </button>

                        </h2>

                        <div
                            id="faq3"
                            className="accordion-collapse collapse"
                            data-bs-parent="#faqAccordion"
                        >

                            <div className="accordion-body">

                                Yes. Many specialists provide online consultation services depending on availability.

                            </div>

                        </div>

                    </div>

                </div>

            </div>

        </section>

    );

};

export default FAQ;