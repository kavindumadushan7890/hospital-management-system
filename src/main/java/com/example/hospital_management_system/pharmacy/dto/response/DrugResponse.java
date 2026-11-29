package com.example.hospital_management_system.pharmacy.dto.response;

import com.example.hospital_management_system.pharmacy.model.DrugForm;
import com.example.hospital_management_system.pharmacy.model.UnitType;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DrugResponse {

    private String genericName;
    private String bradName;
    private String manufacturerName;
    private String countryOfOrigin;
    private Double strength;
    private UnitType unitType;
    private DrugForm form;

}
