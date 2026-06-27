package com.aashrith.hospital_appointment_system.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StatisticsResponse {

    /**
     * Example:
     * BOOKED
     * COMPLETED
     * CARDIOLOGY
     * Dr. Rajesh Kumar
     */
    private String label;

    /**
     * Count for the label.
     */
    private Long value;

    /**
     * Optional percentage for dashboard charts.
     * Example: 42.5
     */
    private Double percentage;

}