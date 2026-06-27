import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { toast } from "react-toastify";

import { useAuth } from "../hooks/useAuth";

const RegisterPage = () => {

    const navigate = useNavigate();

    const { register } = useAuth();

    const [fullName, setFullName] = useState("");

    const [email, setEmail] = useState("");

    const [password, setPassword] = useState("");

    const [loading, setLoading] = useState(false);

    const handleSubmit = async (
        e: React.FormEvent
    ) => {

        e.preventDefault();

        try {

            setLoading(true);

            await register({

                fullName,

                email,

                password,

                role: "ROLE_PATIENT"

            });

            toast.success("Registration Successful");

            navigate("/");

        }

        catch {

            toast.error("Registration Failed");

        }

        finally {

            setLoading(false);

        }

    };

    return (

        <div className="container py-5">

            <div
                className="mx-auto shadow p-4 rounded bg-white"
                style={{
                    maxWidth: "500px"
                }}
            >

                <h2 className="text-center mb-4">

                    Create Account

                </h2>

                <form onSubmit={handleSubmit}>

                    <div className="mb-3">

                        <label className="form-label">

                            Full Name

                        </label>

                        <input

                            className="form-control"

                            value={fullName}

                            onChange={(e) =>

                                setFullName(e.target.value)

                            }

                            required

                        />

                    </div>

                    <div className="mb-3">

                        <label className="form-label">

                            Email

                        </label>

                        <input

                            type="email"

                            className="form-control"

                            value={email}

                            onChange={(e) =>

                                setEmail(e.target.value)

                            }

                            required

                        />

                    </div>

                    <div className="mb-4">

                        <label className="form-label">

                            Password

                        </label>

                        <input

                            type="password"

                            className="form-control"

                            value={password}

                            onChange={(e) =>

                                setPassword(e.target.value)

                            }

                            required

                        />

                    </div>

                    <button

                        className="btn btn-success w-100"

                        disabled={loading}

                    >

                        {

                            loading

                                ? "Creating Account..."

                                : "Register"

                        }

                    </button>

                </form>

                <hr />

                <p className="text-center">

                    Already have an account?

                    {" "}

                    <Link to="/login">

                        Login

                    </Link>

                </p>

            </div>

        </div>

    );

};

export default RegisterPage;