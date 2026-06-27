import { Link } from "react-router-dom";
import {
    FaUserMd,
    FaCalendarAlt,
    FaHospital
} from "react-icons/fa";

const DashboardPage = () => {

    return (

        <div className="container py-5">

            <div className="mb-5">

    <span className="section-tag">

        ADMIN PANEL

    </span>

    <h1 className="section-title">

        Hospital Management Dashboard

    </h1>

    <p className="section-subtitle">

        Manage doctors, appointments and hospital operations from one centralized dashboard.

    </p>

</div>

            <div className="row">

                <div className="col-lg-4 mb-4">

                    <div
    className="card border-0 text-center p-4"
    style={{
        borderRadius:"24px"
    }}
>

                        <FaUserMd
    size={64}
    color="#0F6CBD"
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