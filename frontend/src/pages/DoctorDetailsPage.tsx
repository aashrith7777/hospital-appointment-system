import { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";

import Loader from "../components/common/Loader";
import { doctorService } from "../services/doctorService";

import type { Doctor } from "../types/doctor";
import type { Slot } from "../types/slot";

const DoctorDetailsPage = () => {

    const { id } = useParams();

    const navigate = useNavigate();

    const [doctor, setDoctor] = useState<Doctor>();

    const [slots, setSlots] = useState<Slot[]>([]);

    const [date, setDate] = useState("");

    const [loading, setLoading] = useState(true);

    const [slotLoading, setSlotLoading] = useState(false);

    const [error, setError] = useState("");

    useEffect(() => {

        loadDoctor();

    }, []);

    useEffect(() => {

        if (date) {

            loadSlots();

        }

    }, [date]);

    const loadDoctor = async () => {

        try {

            setLoading(true);

            const response = await doctorService.getDoctorById(Number(id));

            setDoctor(response.data);

        } catch {

            setError("Unable to load doctor details.");

        } finally {

            setLoading(false);

        }

    };

    const loadSlots = async () => {

        try {

            setSlotLoading(true);

            const response = await doctorService.getAvailableSlots(
                Number(id),
                date
            );

            setSlots(response.data);

        } catch {

            setSlots([]);

        } finally {

            setSlotLoading(false);

        }

    };

    if (loading) {

        return <Loader />;

    }

    if (error) {

        return (

            <div className="container py-5">

                <div className="alert alert-danger">

                    {error}

                </div>

            </div>

        );

    }

    if (!doctor) {

        return (

            <div className="container py-5">

                <div className="alert alert-warning">

                    Doctor not found.

                </div>

            </div>

        );

    }

    return (

        <div className="container py-5">

            <div
    className="card"
    style={{
        borderRadius: "24px",
        padding: "20px"
    }}
>

                <div className="card-body">

                    <h2 className="fw-bold mb-3">

    {doctor.name}

</h2>

                    <p className="text-primary fw-semibold">

                        {doctor.specialization}

                    </p>

                    <p>{doctor.qualification}</p>

                    <p>{doctor.experience} Years Experience</p>

                    <p>

                        Working Hours :

                        {" "}

                        {doctor.workStart}

                        {" - "}

                        {doctor.workEnd}

                    </p>

                </div>

            </div>

            <div className="mt-4">

                <label className="form-label fw-semibold">

                    Select Appointment Date

                </label>

                <input

                    type="date"

                    className="form-control"

                    value={date}

                    min={new Date().toISOString().split("T")[0]}

                    onChange={(e) =>

                        setDate(e.target.value)

                    }

                />

            </div>

            {slotLoading && (

                <div className="text-center mt-4">

                    <h5>Loading available slots...</h5>

                </div>

            )}

            {!slotLoading && (

                <div className="row mt-4">

                    {

                        slots.map((slot) => (

                            <div

                                className="col-md-3 mb-3"

                                key={slot.startTime}

                            >

                                <button

                                    className="btn btn-primary w-100 py-3"

                                    onClick={() =>

                                        navigate(

                                            "/book",

                                            {

                                                state: {

                                                    doctor,

                                                    slot,

                                                    date

                                                }

                                            }

                                        )

                                    }

                                >

                                    {slot.startTime}

                                    <br />

                                    <small>

                                        Book Appointment

                                    </small>

                                </button>

                            </div>

                        ))

                    }

                    {

                        date &&

                        slots.length === 0 && (

                            <div className="alert alert-warning mt-3">

                                No appointment slots are available for the selected date.

                            </div>

                        )

                    }

                </div>

            )}

        </div>

    );

};

export default DoctorDetailsPage;