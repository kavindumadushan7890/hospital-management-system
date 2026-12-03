package com.example.hospital_management_system.prescription.service.impl;

import com.example.hospital_management_system.doctor.model.Doctor;
import com.example.hospital_management_system.doctor.repository.DoctorRepository;
import com.example.hospital_management_system.patient.model.Patient;
import com.example.hospital_management_system.patient.repository.PatientRepository;
import com.example.hospital_management_system.pharmacy.exceptions.NotFoundException;
import com.example.hospital_management_system.pharmacy.model.Drug;
import com.example.hospital_management_system.pharmacy.repository.DrugRepository;
import com.example.hospital_management_system.prescription.dto.request.CreatePrescriptionRequest;
import com.example.hospital_management_system.prescription.dto.response.PrescriptionResponse;
import com.example.hospital_management_system.prescription.mapper.PrescriptionItemMapper;
import com.example.hospital_management_system.prescription.mapper.PrescriptionMapper;
import com.example.hospital_management_system.prescription.model.Prescription;
import com.example.hospital_management_system.prescription.model.PrescriptionItem;
import com.example.hospital_management_system.prescription.model.PrescriptionStatus;
import com.example.hospital_management_system.prescription.repository.PrescriptionItemRepository;
import com.example.hospital_management_system.prescription.repository.PrescriptionRepository;
import com.example.hospital_management_system.prescription.service.PrescriptionService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PrescriptionServiceImpl implements PrescriptionService {
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final PrescriptionRepository prescriptionRepository;
    private final PrescriptionMapper prescriptionMapper;
    private final PrescriptionItemMapper prescriptionItemMapper;
    private final PrescriptionItemRepository prescriptionItemRepository;
    private final DrugRepository drugRepository;

    public PrescriptionServiceImpl(DoctorRepository doctorRepository , PatientRepository patientRepository , PrescriptionRepository prescriptionRepository , PrescriptionMapper prescriptionMapper , PrescriptionItemMapper prescriptionItemMapper , PrescriptionItemRepository prescriptionItemRepository, DrugRepository drugRepository){
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
        this.prescriptionRepository = prescriptionRepository;
        this.prescriptionMapper = prescriptionMapper;
        this.prescriptionItemMapper = prescriptionItemMapper;
        this.prescriptionItemRepository = prescriptionItemRepository;
        this.drugRepository = drugRepository;
    }

    @Override
    public void create(Long dId, Long pId, CreatePrescriptionRequest request) throws NotFoundException {

        Doctor doctor = doctorRepository.findById(dId).orElseThrow(
                ()->new NotFoundException("Not found doctor with given id")
        );

        Patient patient = patientRepository.findById(pId).orElseThrow(
                ()->new NotFoundException("Not found patient with given id")
        );

        Prescription prescription = prescriptionMapper.toEntity(request);

        prescription.setDoctor(doctor);
        prescription.setPatient(patient);
        prescription.setStatus(PrescriptionStatus.ACTIVE);

        List<PrescriptionItem> itemList = new ArrayList<>();

        for(var itemRequest : request.getPrescriptionItemRequestList()){
            Drug drug = drugRepository.findById(itemRequest.getDrugId()).orElseThrow(
                    ()->new NotFoundException("Not found drug with given id")
            );

            PrescriptionItem prescriptionItem = prescriptionItemMapper.toEntity(itemRequest);
            prescriptionItem.setDrug(drug);
            prescriptionItem.setPrescription(prescription);

            itemList.add(prescriptionItem);
        }

        prescription.setPrescriptionItems(itemList);

        prescriptionRepository.save(prescription);

    }

    @Override
    public PrescriptionResponse findById(Long id)throws NotFoundException{
        Prescription prescription = prescriptionRepository.findById(id).orElseThrow(
                ()->new NotFoundException("Not found prescription with given id")
        );

        return prescriptionMapper.toResponse(prescription);

    }
}
