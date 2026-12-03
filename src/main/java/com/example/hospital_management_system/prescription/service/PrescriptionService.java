package com.example.hospital_management_system.prescription.service;

import com.example.hospital_management_system.pharmacy.exceptions.NotFoundException;
import com.example.hospital_management_system.prescription.dto.request.CreatePrescriptionRequest;

public interface PrescriptionService {

    void create(Long dId , Long pId , CreatePrescriptionRequest request) throws NotFoundException;
}
