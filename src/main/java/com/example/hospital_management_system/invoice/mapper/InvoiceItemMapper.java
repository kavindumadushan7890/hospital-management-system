package com.example.hospital_management_system.invoice.mapper;

import com.example.hospital_management_system.invoice.dto.request.CreateInvoiceItemRequest;
import com.example.hospital_management_system.invoice.dto.request.DrugRequest;
import com.example.hospital_management_system.invoice.model.InvoiceItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface InvoiceItemMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "unitPrice", ignore = true)
    @Mapping(target = "totalPrice", ignore = true)
    @Mapping(target = "drug", ignore = true)
    @Mapping(target = "invoice", ignore = true)
    @Mapping(target = "quantity", source = "quantity")
    InvoiceItem toEntity(DrugRequest request);

    List<InvoiceItem>toEntityList(List<DrugRequest> requests);
}
