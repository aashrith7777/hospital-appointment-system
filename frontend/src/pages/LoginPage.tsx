import { useState } from "react";
import { useNavigate, Link } from "react-router-dom";
import { toast } from "react-toastify";

import { useAuth } from "../hooks/useAuth";

const LoginPage = () => {

    const navigate = useNavigate();

    const { login } = useAuth();

    const [email, setEmail] = useState("");

    const [password, setPassword] = useState("");

    const [loading, setLoading] = useState(false);

    const handleSubmit = async (
        e: React.FormEvent
    ) => {

        e.preventDefault();

        try {

            setLoading(true);

            await login({

                email,

                password

            });

            const user = JSON.parse(
                localStorage.getItem("user")!
            );

            toast.success("Login Successful");

            if (user.role === "ROLE_ADMIN") {

                navigate("/admin/dashboard");

            } else {

                navigate("/");

            }

        } catch {

            toast.error("Invalid Email or Password");

        } finally {

            setLoading(false);

        }

    };

    return (

        <div className="container py-5">

            <div
                className="mx-auto shadow p-4 rounded bg-white"
                style={{ maxWidth: "450px" }}
            >

                <h2 className="text-center mb-4">

                    Login

                </h2>

                <form onSubmit={handleSubmit}>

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

                        className="btn btn-primary w-100"

                        disabled={loading}

                    >

                        {

                            loading

                                ? "Signing In..."

                                : "Login"

                        }

                    </button>

                </form>

                <hr />

                <p className="text-center">

                    Don't have an account?

                    {" "}

                    <Link to="/register">

                        Register

                    </Link>

                </p>

            </div>

        </div>

    );

};

export default LoginPage;