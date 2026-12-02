package com.example.hospital_management_system.pharmacy.service.impl;

import com.example.hospital_management_system.doctor.exceptions.NotFoundException;
import com.example.hospital_management_system.pharmacy.dto.request.CreateInventoryRequest;
import com.example.hospital_management_system.pharmacy.dto.response.InventoryResponse;
import com.example.hospital_management_system.pharmacy.mapper.InventoryMapper;
import com.example.hospital_management_system.pharmacy.model.Drug;
import com.example.hospital_management_system.pharmacy.model.Inventory;
import com.example.hospital_management_system.pharmacy.repository.DrugRepository;
import com.example.hospital_management_system.pharmacy.repository.InventoryRepository;
import com.example.hospital_management_system.pharmacy.service.InventoryService;
import org.springframework.stereotype.Service;

@Service
public class InventoryServiceImpl implements InventoryService {

    private final InventoryMapper inventoryMapper;
    private final InventoryRepository inventoryRepository;
    private final DrugRepository drugRepository;

    public InventoryServiceImpl(InventoryMapper inventoryMapper , InventoryRepository inventoryRepository , DrugRepository drugRepository){
        this.inventoryMapper = inventoryMapper;
        this.inventoryRepository = inventoryRepository;
        this.drugRepository = drugRepository;
    }

    @Override
    public void create(Long id , CreateInventoryRequest request) throws NotFoundException {

        Drug drug = drugRepository.findById(id).orElseThrow(
                ()->new NotFoundException("Not found drug id with given id")
        );

        Inventory inventory = inventoryMapper.toEntity(request);
        inventory.setDrug(drug);

        inventoryRepository.save(inventory);
    }

    @Override
    public InventoryResponse findById(Long id) throws NotFoundException{

        Inventory inventory = inventoryRepository.findById(id).orElseThrow(
                ()->new NotFoundException("Not found Inventory with given id")
        );

        return inventoryMapper.toResponse(inventory);
    }
}
