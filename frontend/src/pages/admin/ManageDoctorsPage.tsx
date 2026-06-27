import { useEffect, useState } from "react";
import { toast } from "react-toastify";
import Loader from "../../components/common/Loader";
import type { Doctor, DoctorRequest } from "../../types/doctor.ts";
import { doctorService } from "../../services/doctorService";
import DoctorForm from "../../components/admin/DoctorForm";

const ManageDoctorsPage = () => {

    const [doctors, setDoctors] = useState<Doctor[]>([]);
    const [editingDoctor, setEditingDoctor] = useState<Doctor | null>(null);
    const [showForm, setShowForm] = useState(false);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        loadDoctors();
    }, []);

    const loadDoctors = async () => {

        try {

            setLoading(true);

            const response = await doctorService.getDoctors();

            setDoctors(response.data);

        } catch (error) {

            toast.error("Unable to load doctors.");

        } finally {

            setLoading(false);

        }

    };

    const saveDoctor = async (doctor: DoctorRequest) => {

        try {

            if (editingDoctor && editingDoctor.id) {

                await doctorService.updateDoctor(
                    editingDoctor.id,
                    doctor
                );

                toast.success("Doctor Updated Successfully");

            } else {

                await doctorService.createDoctor(doctor);

                toast.success("Doctor Added Successfully");

            }

            setEditingDoctor(null);
            setShowForm(false);

            loadDoctors();

        } catch (error) {

            toast.error("Unable to save doctor.");

        }

    };

    const deleteDoctor = async (id: number) => {

        if (!window.confirm("Delete Doctor?")) return;

        try {

            await doctorService.deleteDoctor(id);

            toast.success("Doctor Deleted Successfully");

            loadDoctors();

        } catch (error) {

            toast.error("Unable to delete doctor.");

        }

    };

    if (loading) {

        return <Loader />;

    }

    return (

        <div className="container py-5">

            <div className="d-flex justify-content-between align-items-center mb-4">

                <div>

<h2 className="fw-bold">

Doctor Management

</h2>

<p className="text-muted">

Add, edit and manage hospital specialists.

</p>

</div>

                <button
                    className="btn btn-primary"
                    onClick={() => {
                        setEditingDoctor(null);
                        setShowForm(true);
                    }}
                >
                    Add Doctor
                </button>

            </div>

            {showForm && (

                <div className="card shadow p-4 mb-4">

                    <DoctorForm
                        doctor={editingDoctor}
                        onSubmit={saveDoctor}
                    />

                    <button
                        className="btn btn-secondary mt-3"
                        onClick={() => {
                            setEditingDoctor(null);
                            setShowForm(false);
                        }}
                    >
                        Cancel
                    </button>

                </div>

            )}

<div className="table-responsive">

<table className="table table-hover align-middle">

                <thead className="table-light">

                    <tr>

                        <th>Name</th>
                        <th>Department</th>
                        <th>Experience</th>
                        <th>Hospital</th>
                        <th>Actions</th>

                    </tr>

                </thead>

                <tbody>

                    {doctors.map((doctor) => (

                        <tr key={doctor.id}>

                            <td>{doctor.name}</td>

                            <td>{doctor.specialization}</td>

                            <td>{doctor.experience} Years</td>

                            <td>{doctor.hospitalName}</td>

                            <td>

                                <button
                                    className="btn btn-outline-primary btn-sm me-2"
                                    onClick={() => {
                                        setEditingDoctor(doctor);
                                        setShowForm(true);
                                    }}
                                >
                                    Edit
                                </button>

                                <button
                                    className="btn btn-outline-danger btn-sm"
                                    onClick={() => deleteDoctor(doctor.id)}
                                >
                                    Delete
                                </button>

                            </td>

                        </tr>

                    ))}

                </tbody>

            </table>
            </div>

        </div>

    );

};

export default ManageDoctorsPage;