import { Link, NavLink, useNavigate } from "react-router-dom";
import { useAuth } from "../../hooks/useAuth";

import "./Navbar.css";

const Navbar = () => {

    const { user, isAuthenticated, logout } = useAuth();

    const navigate = useNavigate();

    const handleLogout = () => {

        logout();

        navigate("/");

    };

    return (

        <nav className="hospital-navbar">

            <div className="container">

                <div className="navbar-wrapper">

                    <Link
                        to="/"
                        className="brand"
                    >

                        <div className="brand-logo">

                            <span>+</span>

                        </div>

                        <div>

                            <h3>ApolloCare</h3>

                            <small>

                                Smart Hospital Platform

                            </small>

                        </div>

                    </Link>

                    <div className="nav-menu">

                        <NavLink
                            to="/"
                            className={({ isActive }) =>
                                isActive ? "active-link" : ""
                            }
                        >
                            Home
                        </NavLink>

                        <NavLink
                            to="/doctors"
                            className={({ isActive }) =>
                                isActive ? "active-link" : ""
                            }
                        >
                            Doctors
                        </NavLink>

                        <NavLink
                            to="/about"
                            className={({ isActive }) =>
                                isActive ? "active-link" : ""
                            }
                        >
                            About
                        </NavLink>

                        <NavLink
                            to="/faq"
                            className={({ isActive }) =>
                                isActive ? "active-link" : ""
                            }
                        >
                            FAQ
                        </NavLink>

                        <NavLink
                            to="/contact"
                            className={({ isActive }) =>
                                isActive ? "active-link" : ""
                            }
                        >
                            Contact
                        </NavLink>

                        {isAuthenticated && user?.role === "ROLE_PATIENT" && (

                            <NavLink
                                to="/my-appointments"
                                className={({ isActive }) =>
                                    isActive ? "active-link" : ""
                                }
                            >
                                My Appointments
                            </NavLink>

                        )}

                        {isAuthenticated && user?.role === "ROLE_ADMIN" && (

                            <NavLink
                                to="/admin/dashboard"
                                className={({ isActive }) =>
                                    isActive ? "active-link" : ""
                                }
                            >
                                Dashboard
                            </NavLink>

                        )}

                    </div>

                    <div className="navbar-actions">

                        {!isAuthenticated ? (

                            <>

                                <Link
                                    to="/login"
                                    className="login-button"
                                >
                                    Login
                                </Link>

                                <Link
                                    to="/register"
                                    className="appointment-button"
                                >
                                    Register
                                </Link>

                            </>

                        ) : (

                            <>

                                <span
                                    style={{
                                        fontWeight: 600,
                                        marginRight: "15px"
                                    }}
                                >
                                    {user?.fullName}
                                </span>

                                {user?.role === "ROLE_PATIENT" && (

                                    <Link
                                        to="/doctors"
                                        className="appointment-button"
                                    >
                                        Book Appointment
                                    </Link>

                                )}

                                <button
                                    className="login-button"
                                    onClick={handleLogout}
                                >
                                    Logout
                                </button>

                            </>

                        )}

                    </div>

                </div>

            </div>

        </nav>

    );

};

export default Navbar;