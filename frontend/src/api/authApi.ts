import api from "./axios";

import type {
    LoginRequest,
    RegisterRequest
} from "../types/auth";

export const login = (

    request: LoginRequest

) =>

    api.post(

        "/auth/login",

        request

    );

export const register = (

    request: RegisterRequest

) =>

    api.post(

        "/auth/register",

        request

    );