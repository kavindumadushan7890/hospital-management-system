package com.example.hospital_management_system.pharmacy.repository;

import com.example.hospital_management_system.pharmacy.model.Drug;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DrugRepository extends JpaRepository<Drug , Long> {

    Long id(Long id);

}
