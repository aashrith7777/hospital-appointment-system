import { BrowserRouter, Routes, Route } from "react-router-dom";

import MainLayout from "../components/layout/MainLayout";

import HomePage from "../pages/HomePage";
import DoctorsPage from "../pages/DoctorsPage";
import DoctorDetailsPage from "../pages/DoctorDetailsPage";
import BookAppointmentPage from "../pages/BookAppointmentPage";
import MyAppointmentsPage from "../pages/MyAppointmentsPage";
import NotFoundPage from "../pages/NotFoundPage";

import DashboardPage from "../pages/admin/DashboardPage";
import ManageDoctorsPage from "../pages/admin/ManageDoctorsPage";
import ManageAppointmentsPage from "../pages/admin/ManageAppointmentsPage";

const AppRouter = () => {
    return (
        <BrowserRouter>

            <Routes>

                <Route path="/" element={<MainLayout />}>

                    <Route index element={<HomePage />} />

                    <Route
                        path="doctors"
                        element={<DoctorsPage />}
                    />

                    <Route
                        path="doctor/:id"
                        element={<DoctorDetailsPage />}
                    />

                    <Route
                        path="book"
                        element={<BookAppointmentPage />}
                    />

                    <Route
                        path="my-appointments"
                        element={<MyAppointmentsPage />}
                    />

                    <Route
                        path="admin/dashboard"
                        element={<DashboardPage />}
                    />

                    <Route
                        path="admin/doctors"
                        element={<ManageDoctorsPage />}
                    />

                    <Route
                        path="admin/appointments"
                        element={<ManageAppointmentsPage />}
                    />

                    <Route
                        path="*"
                        element={<NotFoundPage />}
                    />

                </Route>

            </Routes>

        </BrowserRouter>
    );
};

export default AppRouter;