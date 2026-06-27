import {
    createContext,
    useEffect,
    useState,
    type ReactNode
} from "react";

import { authService } from "../services/authService";

import type {
    AuthenticationResponse,
    LoginRequest,
    RegisterRequest
} from "../types/auth";

interface AuthContextType {

    user: AuthenticationResponse | null;

    login: (
        request: LoginRequest
    ) => Promise<void>;

    register: (
        request: RegisterRequest
    ) => Promise<void>;

    logout: () => void;

    isAuthenticated: boolean;

}

export const AuthContext =

    createContext<AuthContextType>(

        {} as AuthContextType

    );

interface Props {

    children: ReactNode;

}

export const AuthProvider = (

    { children }: Props

) => {

    const [user, setUser] =

        useState<AuthenticationResponse | null>(null);

    useEffect(() => {

        const savedUser =

            localStorage.getItem("user");

        if (savedUser) {

            setUser(

                JSON.parse(savedUser)

            );

        }

    }, []);

    const login = async (

        request: LoginRequest

    ) => {

        const response =

            await authService.login(request);

        localStorage.setItem(

            "token",

            response.token

        );

        localStorage.setItem(

            "user",

            JSON.stringify(response)

        );

        setUser(response);

    };

    const register = async (

        request: RegisterRequest

    ) => {

        const response =

            await authService.register(request);

        localStorage.setItem(

            "token",

            response.token

        );

        localStorage.setItem(

            "user",

            JSON.stringify(response)

        );

        setUser(response);

    };

    const logout = () => {

        localStorage.removeItem("token");

        localStorage.removeItem("user");

        setUser(null);

    };

    return (

        <AuthContext.Provider

            value={{

                user,

                login,

                register,

                logout,

                isAuthenticated: !!user

            }}

        >

            {children}

        </AuthContext.Provider>

    );

};