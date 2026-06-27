import {
    FaBone,
    FaBrain,
    FaHeart,
    FaHospital,
    FaStethoscope,
    FaUserMd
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
                    Browse by Specialization
                </h2>

                <p className="text-muted">
                    Choose from our experienced specialists across multiple medical departments.
                </p>

            </div>

            <div className="row g-4">

                {specializations.map((item) => (

                    <div
                        key={item.title}
                        className="col-md-4 col-lg-2"
                    >

                        <div
                            className="card border-0 shadow h-100 text-center p-4"

                            style={{
                                borderRadius: "18px",
                                cursor: "pointer",
                                transition: "all .3s ease"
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

                ))}

            </div>

        </section>
    );
};

export default SpecializationSection;