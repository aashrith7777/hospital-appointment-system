import { useLocation, useNavigate } from "react-router-dom";
import { useState } from "react";
import { appointmentService } from "../services/appointmentService";
import { toast } from "react-toastify";

const BookAppointmentPage = () => {

    const navigate = useNavigate();

    const { state } = useLocation();

    const { doctor, slot, date } = state || {};

    const [form, setForm] = useState({

        patientName: "",

        patientEmail: "",

        patientPhone: "",

        reason: ""

    });

    if (!doctor || !slot || !date) {

        return (

            <div className="container py-5">

                <h3>No Appointment Selected</h3>

            </div>

        );

    }

    const handleChange = (

        e: React.ChangeEvent<HTMLInputElement | HTMLTextAreaElement>

    ) => {

        setForm({

            ...form,

            [e.target.name]: e.target.value

        });

    };

    const handleSubmit = async (

        e: React.FormEvent

    ) => {

        e.preventDefault();

        try {

            await appointmentService.bookAppointment({

                doctorId: doctor.id,

                patientName: form.patientName,

                patientEmail: form.patientEmail,

                patientPhone: form.patientPhone,

                reason: form.reason,

                appointmentDate: date,

                startTime: slot.startTime

            });

            toast.success("Appointment Booked Successfully!");

            navigate("/my-appointments");

        }

        catch (error: any) {

            if (error.response) {

                toast.error(error.response.data.message);

            }

            else {

                toast.error("Booking Failed");

            }

        }

    };

    return (

        <div className="container py-5">

            <div className="row">

                <div className="col-lg-5">

                    <div className="card shadow">

                        <div className="card-body">

                            <h3>

                                Appointment Details

                            </h3>

                            <hr />

                            <p>

                                <strong>Doctor :</strong>

                                {doctor.name}

                            </p>

                            <p>

                                <strong>Department :</strong>

                                {doctor.specialization}

                            </p>

                            <p>

                                <strong>Date :</strong>

                                {date}

                            </p>

                            <p>

                                <strong>Time :</strong>

                                {slot.startTime}

                            </p>

                        </div>

                    </div>

                </div>

                <div className="col-lg-7">

                    <div className="card shadow">

                        <div className="card-body">

                            <h3>

                                Patient Details

                            </h3>

                            <hr />

                            <form

                                onSubmit={handleSubmit}

                            >

                                <div className="mb-3">

                                    <label>

                                        Patient Name

                                    </label>

                                    <input

                                        className="form-control"

                                        name="patientName"

                                        value={form.patientName}

                                        onChange={handleChange}

                                        required

                                    />

                                </div>

                                <div className="mb-3">

                                    <label>

                                        Email

                                    </label>

                                    <input

                                        className="form-control"

                                        name="patientEmail"

                                        type="email"

                                        value={form.patientEmail}

                                        onChange={handleChange}

                                        required

                                    />

                                </div>

                                <div className="mb-3">

                                    <label>

                                        Phone

                                    </label>

                                    <input

                                        className="form-control"

                                        name="patientPhone"

                                        value={form.patientPhone}

                                        onChange={handleChange}

                                        required

                                    />

                                </div>

                                <div className="mb-3">

                                    <label>

                                        Reason

                                    </label>

                                    <textarea

                                        className="form-control"

                                        rows={4}

                                        name="reason"

                                        value={form.reason}

                                        onChange={handleChange}

                                        required

                                    />

                                </div>

                                <button

                                    className="btn btn-primary btn-lg w-100"

                                >

                                    Confirm Appointment

                                </button>

                            </form>

                        </div>

                    </div>

                </div>

            </div>

        </div>

    );

};

export default BookAppointmentPage;