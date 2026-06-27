import { useEffect, useState } from "react";
import { toast } from "react-toastify";

import Loader from "../../components/common/Loader";

import type { Appointment } from "../../types/appointment";
import type { Doctor } from "../../types/doctor";

import { appointmentService } from "../../services/appointmentService";
import { doctorService } from "../../services/doctorService";

const ManageAppointmentsPage = () => {

    const [doctorId, setDoctorId] = useState("");

    const [email, setEmail] = useState("");

    const [doctors, setDoctors] = useState<Doctor[]>([]);

    const [appointments, setAppointments] = useState<Appointment[]>([]);

    const [loading, setLoading] = useState(false);

    const [date, setDate] = useState(
        new Date().toISOString().split("T")[0]
    );

    useEffect(() => {

        loadDoctors();

    }, []);

    const loadDoctors = async () => {

        try {

            const response = await doctorService.getDoctors();

            setDoctors(response.data);

        }

        catch {

            toast.error("Unable to load doctors.");

        }

    };

    const searchAppointments = async () => {

        try {

            setLoading(true);

            let response;

            if (email.trim() !== "") {

                response =
                    await appointmentService.getAppointments(
                        email
                    );

            }

            else {

                if (!doctorId) {

                    toast.warning(
                        "Please select a doctor."
                    );

                    return;

                }

                response =
                    await appointmentService.getAppointmentsByDoctorAndDate(
                        Number(doctorId),
                        date
                    );

            }

            setAppointments(response.data);

        }

        catch {

            toast.error(
                "Unable to load appointments."
            );

        }

        finally {

            setLoading(false);

        }

    };

    const updateStatus = async (

        id: number,

        status: string

    ) => {

        try {

            await appointmentService.updateAppointmentStatus(

                id,

                { status }

            );

            toast.success(
                "Appointment Updated Successfully"
            );

            searchAppointments();

        }

        catch (error: any) {

            toast.error(

                error.response?.data?.message ||

                "Failed to update appointment."

            );

        }

    };

    if (loading) {

        return <Loader />;

    }

    return (

        <div className="container py-5">

            <div className="mb-5">

                <span className="section-tag">

                    ADMIN PANEL

                </span>

                <h2 className="section-title">

                    Manage Appointments

                </h2>

                <p className="section-subtitle">

                    Search by Patient Email or Doctor Schedule.

                </p>

            </div>

            <div className="row g-3 mb-4">

                <div className="col-lg-4">

                    <input

                        type="email"

                        className="form-control"

                        placeholder="Patient Email"

                        value={email}

                        onChange={(e) =>

                            setEmail(e.target.value)

                        }

                    />

                </div>

                <div className="col-lg-3">

                    <select

                        className="form-select"

                        value={doctorId}

                        onChange={(e) =>

                            setDoctorId(e.target.value)

                        }

                    >

                        <option value="">

                            Select Doctor

                        </option>

                        {

                            doctors.map((doctor) => (

                                <option

                                    key={doctor.id}

                                    value={doctor.id}

                                >

                                    Dr. {doctor.name}

                                </option>

                            ))

                        }

                    </select>

                </div>

                <div className="col-lg-3">

                    <input

                        type="date"

                        className="form-control"

                        value={date}

                        onChange={(e) =>

                            setDate(e.target.value)

                        }

                    />

                </div>

                <div className="col-lg-2">

                    <button

                        className="btn btn-primary w-100"

                        onClick={searchAppointments}

                    >

                        Search

                    </button>

                </div>

            </div>

            <div className="alert alert-secondary mb-4">

                <strong>Search Options</strong>

                <ul className="mb-0 mt-2">

                    <li>

                        Enter a <strong>Patient Email</strong> to view a patient's appointments.

                    </li>

                    <li>

                        Or select a <strong>Doctor</strong> and <strong>Date</strong> to manage appointments.

                    </li>

                </ul>

            </div>

            {

                appointments.length === 0 ? (

                    <div className="alert alert-info">

                        No appointments found.

                    </div>

                ) : (

                    <div className="table-responsive">

                        <table className="table table-hover align-middle">

                            <thead className="table-light">

                                <tr>

                                    <th>Patient</th>

                                    <th>Email</th>

                                    <th>Phone</th>

                                    <th>Date</th>

                                    <th>Time</th>

                                    <th>Reason</th>

                                    <th>Status</th>

                                    <th>Update</th>

                                </tr>

                            </thead>

                            <tbody>

                                {

                                    appointments.map((appointment) => (

                                        <tr key={appointment.id}>

                                            <td>

                                                {appointment.patientName}

                                            </td>

                                            <td>

                                                {appointment.patientEmail}

                                            </td>

                                            <td>

                                                {appointment.patientPhone}

                                            </td>

                                            <td>

                                                {appointment.appointmentDate}

                                            </td>

                                            <td>

                                                {appointment.startTime}

                                            </td>

                                            <td>

                                                {appointment.reason}

                                            </td>

                                            <td>

                                                <span

                                                    className={

                                                        appointment.status === "BOOKED"

                                                            ? "badge bg-primary"

                                                            : appointment.status === "COMPLETED"

                                                            ? "badge bg-success"

                                                            : appointment.status === "CANCELLED"

                                                            ? "badge bg-danger"

                                                            : "badge bg-warning text-dark"

                                                    }

                                                >

                                                    {appointment.status}

                                                </span>

                                            </td>

                                            <td>

                                                <select

                                                    className="form-select"

                                                    value={appointment.status}

                                                    onChange={(e) =>

                                                        updateStatus(

                                                            appointment.id,

                                                            e.target.value

                                                        )

                                                    }

                                                >

                                                    <option>BOOKED</option>

                                                    <option>COMPLETED</option>

                                                    <option>CANCELLED</option>

                                                    <option>NO_SHOW</option>

                                                </select>

                                            </td>

                                        </tr>

                                    ))

                                }

                            </tbody>

                        </table>

                    </div>

                )

            }

        </div>

    );

};

export default ManageAppointmentsPage;