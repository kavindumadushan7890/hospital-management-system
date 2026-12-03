package com.example.hospital_management_system.prescription.mapper;

import com.example.hospital_management_system.prescription.dto.request.CreatePrescriptionItemRequest;
import com.example.hospital_management_system.prescription.model.PrescriptionItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PrescriptionItemMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "prescription", ignore = true)
    @Mapping(target = "drug", ignore = true)
    PrescriptionItem toEntity(CreatePrescriptionItemRequest request);
}
