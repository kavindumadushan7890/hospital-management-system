package com.example.hospital_management_system.prescription.dto.request;

import com.example.hospital_management_system.prescription.model.PrescriptionStatus;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class CreatePrescriptionRequest {

    private String notes;
    //private PrescriptionStatus prescriptionStatus;

    @NotEmpty(message = "Prescription items cannot be empty")
    @Valid
    private List<CreatePrescriptionItemRequest> prescriptionItemRequestList;

}
