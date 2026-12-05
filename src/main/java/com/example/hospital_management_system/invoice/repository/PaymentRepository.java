package com.example.hospital_management_system.invoice.repository;

import com.example.hospital_management_system.invoice.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment , Long> {
}
