package com.example.hospital_management_system.prescription.repository;

import com.example.hospital_management_system.prescription.model.PrescriptionItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PrescriptionItemRepository extends JpaRepository<PrescriptionItem, Long> {
}
