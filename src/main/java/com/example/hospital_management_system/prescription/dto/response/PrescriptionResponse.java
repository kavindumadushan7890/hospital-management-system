package com.example.hospital_management_system.prescription.dto.response;

import com.example.hospital_management_system.pharmacy.model.UnitType;
import com.example.hospital_management_system.prescription.model.FrequencyPerDay;
import com.example.hospital_management_system.prescription.model.PrescriptionStatus;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class PrescriptionResponse {

    private String dName;
    private String pName;
    private String notes;
    private PrescriptionStatus status;

    private List<PrescriptionItemResponse> prescriptionItemResponseList;
}
