package com.example.hospital_management_system.pharmacy.controller;

import com.example.hospital_management_system.doctor.exceptions.NotFoundException;
import com.example.hospital_management_system.pharmacy.dto.request.CreateInventoryRequest;
import com.example.hospital_management_system.pharmacy.dto.response.InventoryResponse;
import com.example.hospital_management_system.pharmacy.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@Validated
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService){
        this.inventoryService = inventoryService;
    }

    @PostMapping(value = "/drugs/{id}/inventory")
    public void crateInventory(@PathVariable Long id , @RequestBody @Valid CreateInventoryRequest request)throws NotFoundException{
        inventoryService.create(id , request);
    }

    @GetMapping(value = "/inventory/{inventoryId}")
    public InventoryResponse findById(@PathVariable("inventoryId") Long id) throws NotFoundException{
        InventoryResponse inventoryResponse = inventoryService.findById(id);
        return inventoryResponse;
    }
}
