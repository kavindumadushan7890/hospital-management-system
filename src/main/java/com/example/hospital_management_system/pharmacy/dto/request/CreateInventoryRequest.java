package com.example.hospital_management_system.pharmacy.dto.request;

import com.example.hospital_management_system.pharmacy.model.StockStatus;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class CreateInventoryRequest {

    @NotBlank(message = "Batch number cannot be empty")
    private String batchNumber;

    @NotNull(message = "Expiry date cannot be empty")
    private LocalDate expiryDate;

    @NotNull(message = "Purchase price cannot be empty")
    private Double purchasePrice;
    
    @NotNull(message = "Selling price cannot be empty")
    private Double sellingPrice;

    @NotNull(message = "Quantity cannot be empty")
    private Integer quantity;

    @NotNull(message = "Minimum stock level cannot be empty")
    private Integer minimumStockLevel;

    @NotNull(message = "Stock status cannot be empty")
    private StockStatus stockStatus;
}
