package com.example.hospital_management_system.prescription.mapper;

import com.example.hospital_management_system.prescription.dto.request.CreatePrescriptionItemRequest;
import com.example.hospital_management_system.prescription.dto.response.PrescriptionItemResponse;
import com.example.hospital_management_system.prescription.model.PrescriptionItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PrescriptionItemMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "prescription", ignore = true)
    @Mapping(target = "drug", ignore = true)
    PrescriptionItem toEntity(CreatePrescriptionItemRequest request);

    default PrescriptionItemResponse toResponse(PrescriptionItem prescriptionItem){

        return PrescriptionItemResponse.builder()
                .drugName(prescriptionItem.getDrug().getGenericName())
                .doseAmount(prescriptionItem.getDoseAmount())
                .unitType(prescriptionItem.getUnitType())
                .frequencyPerDay(prescriptionItem.getFrequencyPerDay())
                .durationDays(prescriptionItem.getDurationDays())
                .quantity(prescriptionItem.getQuantity())
                .instructions(prescriptionItem.getInstructions())
                .build();
    }

    List<PrescriptionItemResponse>toResponseList(List<PrescriptionItem> items);
}
