package com.example.hospital_management_system.invoice.repository;

import com.example.hospital_management_system.invoice.model.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceRepository extends JpaRepository<Invoice , Long> {
}
