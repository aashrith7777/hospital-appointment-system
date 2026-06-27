import { useState } from "react";
import { appointmentService } from "../services/appointmentService";
import type { Appointment } from "../types/appointment";
import { toast } from "react-toastify";
const MyAppointmentsPage = () => {

    const [email, setEmail] = useState("");

    const [appointments, setAppointments] = useState<Appointment[]>([]);

    const [searched, setSearched] = useState(false);

    const loadAppointments = async () => {

        if (!email) {

            toast.warning("Please enter patient email.");

            return;

        }

        try {

            const response =
                await appointmentService.getAppointments(email);

            setAppointments(response.data);

            setSearched(true);

        } catch (error) {

            console.error(error);

            toast.error("Unable to fetch appointments.");

        }

    };

    const cancelAppointment = async (id: number) => {

        const confirmCancel = window.confirm(
            "Cancel this appointment?"
        );

        if (!confirmCancel) return;

        try {

            await appointmentService.cancelAppointment(id);

            toast.success("Appointment Cancelled Successfully");

            loadAppointments();

        } catch (error: any) {

            if (error.response) {

                toast.error(error.response.data.message);

            } else {

                toast.error("Cancellation Failed");

            }

        }

    };

    return (

        <div className="container py-5">

            <h2 className="fw-bold mb-4">

                My Appointments

            </h2>

            <div className="card shadow border-0 mb-5">

                <div className="card-body">

                    <div className="row">

                        <div className="col-md-9">

                            <input

                                type="email"

                                className="form-control"

                                placeholder="Enter your email"

                                value={email}

                                onChange={(e) =>
                                    setEmail(e.target.value)
                                }

                            />

                        </div>

                        <div className="col-md-3">

                            <button

                                className="btn btn-primary w-100"

                                onClick={loadAppointments}

                            >

                                Search

                            </button>

                        </div>

                    </div>

                </div>

            </div>

            {

                searched && appointments.length === 0 && (

                    <div className="alert alert-warning">

                        No Appointments Found

                    </div>

                )

            }

            <div className="row">

                {

                    appointments.map((appointment) => (

                        <div

                            className="col-lg-6 mb-4"

                            key={appointment.id}

                        >

                            <div className="card shadow border-0">

                                <div className="card-body">

                                    <h4>

                                        {appointment.doctorName}

                                    </h4>

                                    <p className="text-primary">

                                        {appointment.specialization}

                                    </p>

                                    <hr />

                                    <p>

                                        <strong>Date:</strong>

                                        {" "}

                                        {appointment.appointmentDate}

                                    </p>

                                    <p>

                                        <strong>Time:</strong>

                                        {" "}

                                        {appointment.startTime}

                                    </p>

                                    <p>

                                        <strong>Status:</strong>

                                        {" "}

                                        <span

                                            className={`badge ${
                                                appointment.status === "BOOKED"
                                                    ? "bg-primary"
                                                    : appointment.status === "COMPLETED"
                                                    ? "bg-success"
                                                    : appointment.status === "NO_SHOW"
                                                    ? "bg-warning"
                                                    : "bg-danger"
                                            }`}

                                        >

                                            {appointment.status}

                                        </span>

                                    </p>

                                    <p>

                                        <strong>Reason:</strong>

                                        {" "}

                                        {appointment.reason}

                                    </p>

                                    {

                                        appointment.status === "BOOKED" && (

                                            <button

                                                className="btn btn-danger"

                                                onClick={() =>
                                                    cancelAppointment(
                                                        appointment.id
                                                    )
                                                }

                                            >

                                                Cancel Appointment

                                            </button>

                                        )

                                    }

                                </div>

                            </div>

                        </div>

                    ))

                }

            </div>

        </div>

    );

};

export default MyAppointmentsPage;