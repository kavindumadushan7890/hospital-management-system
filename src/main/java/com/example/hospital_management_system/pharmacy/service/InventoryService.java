package com.example.hospital_management_system.pharmacy.service;

import com.example.hospital_management_system.doctor.exceptions.NotFoundException;
import com.example.hospital_management_system.pharmacy.dto.request.CreateInventoryRequest;
import com.example.hospital_management_system.pharmacy.dto.response.InventoryResponse;

public interface InventoryService {

    void create(Long id , CreateInventoryRequest request) throws NotFoundException;

    InventoryResponse findById(Long id) throws NotFoundException;
}
