package com.example.hospital_management_system.prescription.mapper;

import com.example.hospital_management_system.prescription.dto.request.CreatePrescriptionRequest;
import com.example.hospital_management_system.prescription.dto.response.PrescriptionResponse;
import com.example.hospital_management_system.prescription.model.Prescription;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring" , uses = {PrescriptionItemMapper.class})
public interface PrescriptionMapper {

    @Mapping(target = "id" , ignore = true)
    @Mapping(target = "doctor" , ignore = true)
    @Mapping(target = "patient", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "prescriptionDate", ignore = true)
    @Mapping(target = "prescriptionItems", ignore = true)
    public Prescription toEntity(CreatePrescriptionRequest request);


    @Mapping(target = "dName",
            expression = "java(prescription.getDoctor().getFirstName() + \" \" + prescription.getDoctor().getLastName())")
    @Mapping(target = "pName",
            expression = "java(prescription.getPatient().getFirstName() + \" \" + prescription.getPatient().getLastName())")
    @Mapping(target = "prescriptionItemResponseList",
            source = "prescriptionItems")
    PrescriptionResponse toResponse(Prescription prescription);
}
