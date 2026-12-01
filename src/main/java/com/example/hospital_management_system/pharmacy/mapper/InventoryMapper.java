package com.example.hospital_management_system.pharmacy.mapper;

import com.example.hospital_management_system.pharmacy.dto.request.CreateInventoryRequest;
import com.example.hospital_management_system.pharmacy.model.Inventory;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface InventoryMapper {

    Inventory toEntity(CreateInventoryRequest request);
}
