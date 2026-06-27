import {
    FaHeart,
    FaBrain,
    FaBone,
    FaUserMd,
    FaStethoscope,
    FaHospital
} from "react-icons/fa";

const specializations = [

    {
        title: "Cardiology",
        icon: <FaHeart size={40} />,
        color: "#E74C3C"
    },

    {
        title: "Neurology",
        icon: <FaBrain size={40} />,
        color: "#3498DB"
    },

    {
        title: "Orthopedics",
        icon: <FaBone size={40} />,
        color: "#27AE60"
    },

    {
        title: "Dermatology",
        icon: <FaUserMd size={40} />,
        color: "#9B59B6"
    },

    {
        title: "General Medicine",
        icon: <FaStethoscope size={40} />,
        color: "#F39C12"
    },

    {
        title: "Oncology",
        icon: <FaHospital size={40} />,
        color: "#16A085"
    }

];

const SpecializationSection = () => {

    return (

        <section className="container py-5">

            <div className="text-center mb-5">

                <h2 className="fw-bold">

                    Our Specializations

                </h2>

                <p className="text-muted">

                    Experienced specialists across multiple departments.

                </p>

            </div>

            <div className="row g-4">

                {

                    specializations.map((item) => (

                        <div
                            className="col-md-4 col-lg-2"
                            key={item.title}
                        >

                            <div
                                className="card border-0 shadow h-100 text-center p-4"

                                style={{

                                    borderRadius: "18px",

                                    transition: "0.3s"

                                }}

                            >

                                <div

                                    className="mb-3"

                                    style={{

                                        color: item.color

                                    }}

                                >

                                    {item.icon}

                                </div>

                                <h6 className="fw-bold">

                                    {item.title}

                                </h6>

                            </div>

                        </div>

                    ))

                }

            </div>

        </section>

    );

};

export default SpecializationSection;