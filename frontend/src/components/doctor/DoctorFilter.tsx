interface Props {

    specialization: string;

    setSpecialization: (value: string) => void;

}

const DoctorFilter = ({
    specialization,
    setSpecialization
}: Props) => {

    return (

        <select

            className="form-select"

            value={specialization}

            onChange={(e) =>
                setSpecialization(e.target.value)
            }

        >

            <option value="">All Specializations</option>

            <option value="CARDIOLOGY">Cardiology</option>

            <option value="NEUROLOGY">Neurology</option>

            <option value="ORTHOPEDICS">Orthopedics</option>

            <option value="DERMATOLOGY">Dermatology</option>

            <option value="GENERAL_MEDICINE">
                General Medicine
            </option>

            <option value="ONCOLOGY">
                Oncology
            </option>

        </select>

    );

};

export default DoctorFilter;