import { Link } from "react-router-dom";
import type { Doctor } from "../../types/doctor";

interface Props {
    doctor: Doctor;
}

const DoctorCard = ({ doctor }: Props) => {
    return (
        <div className="doctor-card">

            <div className="doctor-image">

                <img
                    src={`https://ui-avatars.com/api/?name=${encodeURIComponent(
                        doctor.name
                    )}&background=005BAC&color=ffffff&size=512`}
                    alt={doctor.name}
                />

                <span className="available">
                    Available
                </span>

            </div>

            <div className="doctor-content">

    <h4>{doctor.name}</h4>

    <p className="specialization">

        {doctor.specialization}

    </p>

    <p>

        {doctor.qualification}

    </p>

    <div className="experience">

        ⭐ {doctor.experience}+ Years Experience

    </div>

    <div className="doctor-buttons">

        <Link

            to={`/doctor/${doctor.id}`}

            className="secondary-btn"

        >

            View Profile →

        </Link>

    </div>

</div>

        </div>
    );
};

export default DoctorCard;