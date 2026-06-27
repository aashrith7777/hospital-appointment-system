export const Role = {

    ADMIN: "ADMIN",

    PATIENT: "PATIENT"

} as const;

export type Role = (typeof Role)[keyof typeof Role];