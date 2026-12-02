package com.example.hospital_management_system.pharmacy.mapper;

import com.example.hospital_management_system.pharmacy.dto.request.CreateInventoryRequest;
import com.example.hospital_management_system.pharmacy.dto.response.InventoryResponse;
import com.example.hospital_management_system.pharmacy.model.Inventory;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface InventoryMapper {

    Inventory toEntity(CreateInventoryRequest request);

    default InventoryResponse toResponse(Inventory inventory){
        return InventoryResponse.builder()
                .batchNumber(inventory.getBatchNumber())
                .drugName(inventory.getDrug().getGenericName())
                .expiryDate(inventory.getExpiryDate())
                .purchasePrice(inventory.getPurchasePrice())
                .sellingPrice(inventory.getSellingPrice())
                .quantity(inventory.getQuantity())
                .minimumStockLevel(inventory.getMinimumStockLevel())
                .stockStatus(inventory.getStockStatus())
                .build();
    }
}
