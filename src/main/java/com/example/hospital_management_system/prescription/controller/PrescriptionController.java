package com.example.hospital_management_system.prescription.controller;

import com.example.hospital_management_system.pharmacy.exceptions.NotFoundException;
import com.example.hospital_management_system.prescription.dto.request.CreatePrescriptionRequest;
import com.example.hospital_management_system.prescription.service.PrescriptionService;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Validated
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    public PrescriptionController(PrescriptionService prescriptionService){
        this.prescriptionService = prescriptionService;
    }

    @PostMapping(value = "/doctors/{dId}/patients/{pId}/prescriptions")
    public void createPrescription(@PathVariable Long dId , @PathVariable Long pId , @Valid @RequestBody CreatePrescriptionRequest request)throws NotFoundException{

        prescriptionService.create(dId , pId , request);
    }
}
