import type{ Doctor } from "../../types/doctor";
import { Link } from "react-router-dom";

interface Props {
    doctor: Doctor;
}

const DoctorCard = ({ doctor }: Props) => {

    return (

        <div className="card shadow border-0 h-100">

            <img
                src={`https://ui-avatars.com/api/?name=${doctor.name}&background=005BAB&color=fff`}
                className="card-img-top"
                alt={doctor.name}
            />

            <div className="card-body">

                <h5>{doctor.name}</h5>

                <p className="text-primary">

                    {doctor.specialization}

                </p>

                <p>

                    {doctor.qualification}

                </p>

                <p>

                    {doctor.experience} Years Experience

                </p>

            </div>

            <div className="card-footer bg-white border-0">

                <Link
                    className="btn btn-primary w-100"
                    to={`/doctor/${doctor.id}`}
                >

                    View Profile

                </Link>

            </div>

        </div>

    );

};

export default DoctorCard;