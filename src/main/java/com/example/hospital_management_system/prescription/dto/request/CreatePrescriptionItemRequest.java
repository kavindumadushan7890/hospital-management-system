package com.example.hospital_management_system.prescription.dto.request;

import com.example.hospital_management_system.pharmacy.model.UnitType;
import com.example.hospital_management_system.prescription.model.FrequencyPerDay;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class CreatePrescriptionItemRequest {

    @NotNull(message = "Drug ID is required")
    private Long drugId;

    @NotNull(message = "Dose amount is required")
    @Positive
    private Integer doseAmount;

    @NotNull(message = "Unit type is required")
    private UnitType unitType;

    @NotNull(message = "Frequency per day is required")
    private FrequencyPerDay frequencyPerDay;

    @NotNull(message = "Duration is required")
    @Positive
    private Integer durationDays;

    @NotNull(message = "Quantity is required")
    @Positive
    private Integer quantity;

    private String instructions;
}
