package com.example.hospital_management_system.pharmacy.service.impl;

import com.example.hospital_management_system.doctor.exceptions.NotFoundException;
import com.example.hospital_management_system.pharmacy.dto.request.CreateDrugRequest;
import com.example.hospital_management_system.pharmacy.dto.response.DrugResponse;
import com.example.hospital_management_system.pharmacy.mapper.DrugMapper;
import com.example.hospital_management_system.pharmacy.model.Drug;
import com.example.hospital_management_system.pharmacy.model.Manufacturer;
import com.example.hospital_management_system.pharmacy.repository.DrugRepository;
import com.example.hospital_management_system.pharmacy.repository.ManufacturerRepository;
import com.example.hospital_management_system.pharmacy.service.DrugService;
import org.springframework.stereotype.Service;

@Service
public class DrugServiceImpl implements DrugService {

    private final DrugRepository drugRepository;
    private final DrugMapper drugMapper;
    private final ManufacturerRepository manufacturerRepository;

    public DrugServiceImpl(DrugRepository drugRepository , DrugMapper drugMapper , ManufacturerRepository manufacturerRepository){
        this.drugRepository = drugRepository;
        this.drugMapper = drugMapper;
        this.manufacturerRepository = manufacturerRepository;
    }

    @Override
    public void create(CreateDrugRequest request) throws NotFoundException {
        Manufacturer manufacturer = manufacturerRepository.findById(request.getManufacturerId()).orElseThrow(
                ()->new NotFoundException("Manufacturer not found with ID")
        );

        Drug drug = drugMapper.toEntity(request);

        drug.setManufacturer(manufacturer);

        drugRepository.save(drug);
    }

    @Override
    public DrugResponse findById(Long id)throws NotFoundException{

        Drug drug = drugRepository.findById(id).orElseThrow(
                ()->new NotFoundException("Not found drug with given id")
        );

        return drugMapper.toResponse(drug);


    }

}
