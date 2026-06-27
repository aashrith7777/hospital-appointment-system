package com.aashrith.hospital_appointment_system.service;

import com.aashrith.hospital_appointment_system.dto.response.SlotResponse;

import java.time.LocalDate;
import java.util.List;

public interface SlotGenerationService {

    List<SlotResponse> getAvailableSlots(Long doctorId, LocalDate date);

}
