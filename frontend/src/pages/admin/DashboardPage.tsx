import { Link } from "react-router-dom";
import {
    FaUserMd,
    FaCalendarAlt,
    FaHospital
} from "react-icons/fa";

const DashboardPage = () => {

    return (

        <div className="container py-5">

            <h1 className="fw-bold mb-5">

                Admin Dashboard

            </h1>

            <div className="row">

                <div className="col-lg-4 mb-4">

                    <div className="card shadow border-0 text-center p-4">

                        <FaUserMd
                            size={55}
                            color="#005BAB"
                        />

                        <h3 className="mt-3">

                            Doctors

                        </h3>

                        <p>

                            Add, Update and Delete Doctors

                        </p>

                        <Link

                            to="/admin/doctors"

                            className="btn btn-primary"

                        >

                            Manage Doctors

                        </Link>

                    </div>

                </div>

                <div className="col-lg-4 mb-4">

                    <div className="card shadow border-0 text-center p-4">

                        <FaCalendarAlt
                            size={55}
                            color="#00A651"
                        />

                        <h3 className="mt-3">

                            Appointments

                        </h3>

                        <p>

                            Update Appointment Status

                        </p>

                        <Link

                            to="/admin/appointments"

                            className="btn btn-success"

                        >

                            Manage Appointments

                        </Link>

                    </div>

                </div>

                <div className="col-lg-4 mb-4">

                    <div className="card shadow border-0 text-center p-4">

                        <FaHospital
                            size={55}
                            color="#F39C12"
                        />

                        <h3 className="mt-3">

                            Hospital

                        </h3>

                        <p>

                            Smart Appointment Scheduling

                        </p>

                    </div>

                </div>

            </div>

        </div>

    );

};

export default DashboardPage;