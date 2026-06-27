import { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import type { Doctor } from "../types/doctor";
import type { Slot } from "../types/slot";
import { doctorService } from "../services/doctorService";
import Loader from "../components/common/Loader";

const DoctorDetailsPage = () => {

    const { id } = useParams();

    const navigate = useNavigate();

    const [doctor, setDoctor] = useState<Doctor>();

    const [slots, setSlots] = useState<Slot[]>([]);

    const [date, setDate] = useState("");

    const [loading, setLoading] = useState(true);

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

            const response =

                await doctorService.getDoctorById(Number(id));

            setDoctor(response.data);

        }

        finally {

            setLoading(false);

        }

    };

    const loadSlots = async () => {

        const response =

            await doctorService.getAvailableSlots(

                Number(id),

                date

            );

        setSlots(response.data);

    };

    if (loading)

        return <Loader />;

    if (!doctor)

        return (

            <div className="container py-5">

                Doctor Not Found

            </div>

        );

    return (

        <div className="container py-5">

            <div className="card shadow">

                <div className="card-body">

                    <h2>{doctor.name}</h2>

                    <p>{doctor.specialization}</p>

                    <p>{doctor.qualification}</p>

                    <p>{doctor.experience} Years Experience</p>

                    <p>

                        {doctor.workStart}

                        -

                        {doctor.workEnd}

                    </p>

                </div>

            </div>

            <div className="mt-4">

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

            <div className="row mt-4">

                {

                    slots.map(

                        slot => (

                            <div

                                className="col-md-3 mb-3"

                                key={slot.startTime}

                            >

                                <button

                                    className="btn btn-outline-primary w-100"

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

                                </button>

                            </div>

                        )

                    )

                }

            </div>

        </div>

    );

};

export default DoctorDetailsPage;