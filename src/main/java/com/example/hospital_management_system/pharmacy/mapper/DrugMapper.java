package com.example.hospital_management_system.pharmacy.mapper;

import com.example.hospital_management_system.pharmacy.dto.request.CreateDrugRequest;
import com.example.hospital_management_system.pharmacy.model.Drug;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DrugMapper {

    @Mapping(target = "id" , ignore = true)
    @Mapping(target = "manufacturer" , ignore = true)
    @Mapping(target = "prescriptionItems" , ignore = true)
    @Mapping(target = "inventories" , ignore = true)
    @Mapping(target = "invoiceItems" , ignore = true)
    Drug toEntity(CreateDrugRequest request);

}
