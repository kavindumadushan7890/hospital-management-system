package com.example.hospital_management_system.pharmacy.controller;

import com.example.hospital_management_system.doctor.exceptions.NotFoundException;
import com.example.hospital_management_system.pharmacy.dto.request.CreateDrugRequest;
import com.example.hospital_management_system.pharmacy.service.DrugService;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Validated
public class DrugController {

    private final DrugService drugService;

    public DrugController(DrugService drugService){
        this.drugService = drugService;
    }

    @PostMapping(value = "/drugs")
    public void createDrug(@RequestBody @Valid CreateDrugRequest request) throws NotFoundException {
        drugService.create(request);
    }

}








