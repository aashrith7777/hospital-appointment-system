import { useEffect, useState } from "react";
import type { Doctor, DoctorRequest } from "../../types/doctor";

interface Props {

    doctor?: Doctor | null;

    onSubmit: (doctor: DoctorRequest) => void;

}

const DoctorForm = ({

    doctor,

    onSubmit

}: Props) => {

    const [formData, setFormData] = useState<DoctorRequest>({

        name: "",

        specialization: "CARDIOLOGY",

        qualification: "",

        experience: 1,

        hospitalName: "",

        workStart: "09:00",

        workEnd: "17:00",

        slotMinutes: 30,

        active: true

    });

    useEffect(() => {

    if (doctor && doctor.id) {

        setFormData({

            name: doctor.name,

            specialization: doctor.specialization,

            qualification: doctor.qualification,

            experience: doctor.experience,

            hospitalName: doctor.hospitalName,

            workStart: doctor.workStart,

            workEnd: doctor.workEnd,

            slotMinutes: doctor.slotMinutes,

            active: doctor.active

        });

    } else {

        setFormData({

            name: "",

            specialization: "CARDIOLOGY",

            qualification: "",

            experience: 1,

            hospitalName: "",

            workStart: "09:00",

            workEnd: "17:00",

            slotMinutes: 30,

            active: true

        });

    }

}, [doctor]);

    const handleChange = (

    e: React.ChangeEvent<HTMLInputElement | HTMLSelectElement>

) => {

    const { name, value } = e.target;

    setFormData({

        ...formData,

        [name]:

            name === "experience" ||

            name === "slotMinutes"

                ? Number(value)

                : value

    });

};

    const submit = (

        e: React.FormEvent

    ) => {

        e.preventDefault();

        onSubmit(formData);

    };

    return (

        <form onSubmit={submit}>

            <div className="row">

                <div className="col-md-6 mb-3">

                    <label className="form-label">

                        Doctor Name

                    </label>

                    <input

                        className="form-control"

                        name="name"

                        value={formData.name}

                        onChange={handleChange}

                        required

                    />

                </div>

                <div className="col-md-6 mb-3">

                    <label className="form-label">

                        Specialization

                    </label>

                    <select

                        className="form-select"

                        name="specialization"

                        value={formData.specialization}

                        onChange={handleChange}

                    >

                        <option>CARDIOLOGY</option>

                        <option>NEUROLOGY</option>

                        <option>ORTHOPEDICS</option>

                        <option>DERMATOLOGY</option>

                        <option>GENERAL_MEDICINE</option>

                        <option>ONCOLOGY</option>

                    </select>

                </div>

                <div className="col-md-6 mb-3">

                    <label className="form-label">

                        Qualification

                    </label>

                    <input

                        className="form-control"

                        name="qualification"

                        value={formData.qualification}

                        onChange={handleChange}

                    />

                </div>

                <div className="col-md-6 mb-3">

                    <label className="form-label">

                        Experience

                    </label>

                    <input

                        type="number"

                        className="form-control"

                        name="experience"

                        value={formData.experience}

                        onChange={handleChange}

                    />

                </div>

                <div className="col-md-12 mb-3">

                    <label className="form-label">

                        Hospital Name

                    </label>

                    <input

                        className="form-control"

                        name="hospitalName"

                        value={formData.hospitalName}

                        onChange={handleChange}

                    />

                </div>

                <div className="col-md-4 mb-3">

                    <label className="form-label">

                        Start Time

                    </label>

                    <input

                        type="time"

                        className="form-control"

                        name="workStart"

                        value={formData.workStart}

                        onChange={handleChange}

                    />

                </div>

                <div className="col-md-4 mb-3">

                    <label className="form-label">

                        End Time

                    </label>

                    <input

                        type="time"

                        className="form-control"

                        name="workEnd"

                        value={formData.workEnd}

                        onChange={handleChange}

                    />

                </div>

                <div className="col-md-4 mb-3">

                    <label className="form-label">

                        Slot Minutes

                    </label>

                    <input

                        type="number"

                        className="form-control"

                        name="slotMinutes"

                        value={formData.slotMinutes}

                        onChange={handleChange}

                    />

                </div>

            </div>

            <button

                className="btn btn-primary px-5 py-2"

                type="submit"

            >

                {

                    doctor?.id

                        ? "Update Doctor"

                        : "Add Doctor"

                }

            </button>

        </form>

    );

};

export default DoctorForm;