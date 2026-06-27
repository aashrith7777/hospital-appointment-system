import { useState } from "react";
import type { Appointment } from "../../types/appointment";
import { appointmentService } from "../../services/appointmentService";
import { toast } from "react-toastify";
import Loader from "../../components/common/Loader";

const ManageAppointmentsPage = () => {

    const [email, setEmail] = useState("");

    const [appointments, setAppointments] = useState<Appointment[]>([]);

    const [loading,setLoading] = useState(false);
    const searchAppointments = async () => {

    if (!email) {

        toast.warning("Please enter patient email.");

        return;

    }

    try {

        setLoading(true);

        const response =
            await appointmentService.getAppointments(email);

        setAppointments(response.data);

    }

    catch (error) {

        console.error(error);

        toast.error("Unable to load appointments.");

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

                {

                    status

                }

            );

            searchAppointments();

        }

        catch (error: any) {

            toast.error(error.response?.data?.message || "Failed to update appointment.");

        }

    };
    if (loading) {

    return <Loader />;

}

    return (

        <div className="container py-5">

            <h2 className="mb-4">

                Manage Appointments

            </h2>

            <div className="row mb-5">

                <div className="col-md-9">

                    <input

                        className="form-control"

                        placeholder="Patient Email"

                        value={email}

                        onChange={(e) =>
                            setEmail(e.target.value)
                        }

                    />

                </div>

                <div className="col-md-3">

                    <button

                        className="btn btn-primary w-100"

                        onClick={searchAppointments}

                    >

                        Search

                    </button>

                </div>

            </div>

            <table className="table table-bordered">

                <thead>

                    <tr>

                        <th>Doctor</th>

                        <th>Date</th>

                        <th>Time</th>

                        <th>Status</th>

                        <th>Update</th>

                    </tr>

                </thead>

                <tbody>

                    {

                        appointments.map(

                            appointment => (

                                <tr key={appointment.id}>

                                    <td>

                                        {appointment.doctorName}

                                    </td>

                                    <td>

                                        {appointment.appointmentDate}

                                    </td>

                                    <td>

                                        {appointment.startTime}

                                    </td>

                                    <td>

                                        {appointment.status}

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

                                            <option>

                                                BOOKED

                                            </option>

                                            <option>

                                                COMPLETED

                                            </option>

                                            <option>

                                                CANCELLED

                                            </option>

                                            <option>

                                                NO_SHOW

                                            </option>

                                        </select>

                                    </td>

                                </tr>

                            )

                        )

                    }

                </tbody>

            </table>

        </div>

    );

};

export default ManageAppointmentsPage;