package com.example.hospital_management_system.pharmacy.dto.request;

import com.example.hospital_management_system.pharmacy.model.DrugForm;
import com.example.hospital_management_system.pharmacy.model.UnitType;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class CreateDrugRequest {

    @NotBlank(message = "Drug name cannot be empty")
    private String genericName;

    @NotBlank(message = "Brand name cannot be empty")
    private String brandName;

    @NotNull(message = "Strength cannot be empty")
    @Positive(message = "Strength must be greater than zero")
    private Double strength;

    @NotNull(message = "Unit type cannot be empty")
    private UnitType unitType;

    @NotNull(message = "Form cannot be empty")
    private DrugForm form;

    @NotNull(message = "Manufacturer ID cannot be empty")
    private Long manufacturerId;

}
