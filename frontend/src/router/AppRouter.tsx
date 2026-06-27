import { BrowserRouter, Routes, Route } from "react-router-dom";
import ScrollToTop from "../components/common/ScrollToTop";
import MainLayout from "../components/layout/MainLayout";

import HomePage from "../pages/HomePage";
import DoctorsPage from "../pages/DoctorsPage";
import DoctorDetailsPage from "../pages/DoctorDetailsPage";
import BookAppointmentPage from "../pages/BookAppointmentPage";
import MyAppointmentsPage from "../pages/MyAppointmentsPage";

import AboutPage from "../pages/AboutPage";
import ContactPage from "../pages/ContactPage";
import FAQPage from "../pages/FAQPage";

import LoginPage from "../pages/LoginPage";
import RegisterPage from "../pages/RegisterPage";

import DashboardPage from "../pages/admin/DashboardPage";
import ManageDoctorsPage from "../pages/admin/ManageDoctorsPage";
import ManageAppointmentsPage from "../pages/admin/ManageAppointmentsPage";
import ProtectedRoute from "../routes/ProtectedRoute";
import NotFoundPage from "../pages/NotFoundPage";

const AppRouter = () => {

    return (

        <BrowserRouter>
            <ScrollToTop />
            <Routes>

                <Route
                    path="/"
                    element={<MainLayout />}
                >

                    <Route
                        index
                        element={<HomePage />}
                    />

                    <Route
                        path="doctors"
                        element={<DoctorsPage />}
                    />

                    <Route
                        path="doctor/:id"
                        element={<DoctorDetailsPage />}
                    />

                    <Route
                        path="about"
                        element={<AboutPage />}
                    />

                    <Route
                        path="contact"
                        element={<ContactPage />}
                    />

                    <Route
                        path="faq"
                        element={<FAQPage />}
                    />

                    <Route
                        path="login"
                        element={<LoginPage />}
                    />

                    <Route
                        path="register"
                        element={<RegisterPage />}
                    />

                    <Route
    path="book"
    element={
        <ProtectedRoute>
            <BookAppointmentPage />
        </ProtectedRoute>
    }
/>

<Route
    path="my-appointments"
    element={
        <ProtectedRoute>
            <MyAppointmentsPage />
        </ProtectedRoute>
    }
/>

<Route
    path="admin/dashboard"
    element={
        <ProtectedRoute role="ROLE_ADMIN">
            <DashboardPage />
        </ProtectedRoute>
    }
/>

<Route
    path="admin/doctors"
    element={
        <ProtectedRoute role="ROLE_ADMIN">
            <ManageDoctorsPage />
        </ProtectedRoute>
    }
/>

<Route
    path="admin/appointments"
    element={
        <ProtectedRoute role="ROLE_ADMIN">
            <ManageAppointmentsPage />
        </ProtectedRoute>
    }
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