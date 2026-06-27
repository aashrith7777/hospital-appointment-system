import { Link, NavLink } from "react-router-dom";

import "./Navbar.css";

const Navbar = () => {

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

                            <h3>

                                ApolloCare

                            </h3>

                            <small>

                                Smart Hospital Platform

                            </small>

                        </div>

                    </Link>

                    <div className="nav-menu">

                        <NavLink

                            to="/"

                            className={({ isActive }) =>

                                isActive

                                    ? "active-link"

                                    : ""

                            }

                        >

                            Home

                        </NavLink>

                        <NavLink

                            to="/doctors"

                            className={({ isActive }) =>

                                isActive

                                    ? "active-link"

                                    : ""

                            }

                        >

                            Doctors

                        </NavLink>

                        <NavLink

                            to="/my-appointments"

                            className={({ isActive }) =>

                                isActive

                                    ? "active-link"

                                    : ""

                            }

                        >

                            My Appointments

                        </NavLink>

                        <NavLink

                            to="/admin/dashboard"

                            className={({ isActive }) =>

                                isActive

                                    ? "active-link"

                                    : ""

                            }

                        >

                            Admin

                        </NavLink>

                    </div>

                    <Link

                        to="/book"

                        className="appointment-button"

                    >

                        Book Appointment

                    </Link>

                </div>

            </div>

        </nav>

    );

};

export default Navbar;