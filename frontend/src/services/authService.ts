import * as authApi from "../api/authApi";

import type {
    LoginRequest,
    RegisterRequest,
    AuthenticationResponse
} from "../types/auth";

export const authService = {

    async login(
        request: LoginRequest
    ): Promise<AuthenticationResponse> {

        const response = await authApi.login(request);

        return response.data;

    },

    async register(
        request: RegisterRequest
    ): Promise<AuthenticationResponse> {

        const response = await authApi.register(request);

        return response.data;

    }

};