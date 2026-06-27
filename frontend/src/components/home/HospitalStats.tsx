import {
    FaAward,
    FaHospital,
    FaUserMd,
    FaUsers
} from "react-icons/fa";

import "./HospitalStats.css";

interface Stat {
    icon: React.ReactNode;
    number: string;
    label: string;
}

const stats: Stat[] = [
    {
        icon: <FaUserMd />,
        number: "50+",
        label: "Expert Doctors"
    },
    {
        icon: <FaHospital />,
        number: "20+",
        label: "Specializations"
    },
    {
        icon: <FaUsers />,
        number: "10,000+",
        label: "Happy Patients"
    },
    {
        icon: <FaAward />,
        number: "15+",
        label: "Years of Excellence"
    }
];

const HospitalStats = () => {
    return (
        <section className="hospital-stats">
            <div className="container">
                <div className="row">

                    {stats.map((stat) => (
                        <div
                            key={stat.label}
                            className="col-lg-3 col-md-6 mb-4"
                        >
                            <div className="stat-card">

                                <div className="stat-icon">
                                    {stat.icon}
                                </div>

                                <h2>{stat.number}</h2>

                                <p>{stat.label}</p>

                            </div>
                        </div>
                    ))}

                </div>
            </div>
        </section>
    );
};

export default HospitalStats;