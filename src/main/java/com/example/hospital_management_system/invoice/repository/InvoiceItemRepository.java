package com.example.hospital_management_system.invoice.repository;

import com.example.hospital_management_system.invoice.model.InvoiceItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceItemRepository extends JpaRepository<InvoiceItem , Long> {
}
