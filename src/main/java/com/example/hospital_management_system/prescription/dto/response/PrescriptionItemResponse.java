package com.example.hospital_management_system.prescription.dto.response;

import com.example.hospital_management_system.pharmacy.model.UnitType;
import com.example.hospital_management_system.prescription.model.FrequencyPerDay;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PrescriptionItemResponse {

    private String drugName;
    private Integer doseAmount;
    private UnitType unitType;
    private FrequencyPerDay frequencyPerDay;
    private Integer durationDays;
    private Integer quantity;
    private String instructions;

}
