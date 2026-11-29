package com.example.hospital_management_system.pharmacy.service;

import com.example.hospital_management_system.doctor.exceptions.NotFoundException;
import com.example.hospital_management_system.pharmacy.dto.request.CreateDrugRequest;
import com.example.hospital_management_system.pharmacy.dto.response.DrugResponse;

public interface DrugService {

    void create(CreateDrugRequest request) throws NotFoundException;

    DrugResponse findById(Long id) throws NotFoundException;
}
