import { Navigate } from "react-router-dom";
import type { ReactElement } from "react";

import { useAuth } from "../hooks/useAuth";

interface Props {

    children: ReactElement;

    role?: string;

}

const ProtectedRoute = ({ children, role }: Props) => {

    const { user, isAuthenticated } = useAuth();

    if (!isAuthenticated) {

        return <Navigate to="/login" replace />;

    }

    if (role && user?.role !== role) {

        return <Navigate to="/" replace />;

    }

    return children;

};

export default ProtectedRoute;