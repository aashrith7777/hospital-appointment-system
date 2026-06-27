export interface LoginRequest {
    email: string;
    password: string;
}

export interface RegisterRequest {
    fullName: string;
    email: string;
    password: string;
    role: "ROLE_ADMIN" | "ROLE_PATIENT";
}

export interface AuthenticationResponse {
    token: string;
    type: string;
    userId: number;
    fullName: string;
    email: string;
    role: string;
}