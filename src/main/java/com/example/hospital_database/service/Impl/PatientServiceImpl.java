package com.example.hospital_database.service.Impl;

import com.example.hospital_database.dto.request.PatientRequest;
import com.example.hospital_database.dto.response.PatientResponse;
import com.example.hospital_database.exception.ResourceNotFoundException;
import com.example.hospital_database.model.Patient;
import com.example.hospital_database.repository.PatientRepository;
import com.example.hospital_database.service.PatientService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Slf4j
@Service
public class PatientServiceImpl implements PatientService {
    @Autowired
    private PatientRepository patientRepository;

    public PatientResponse getById(Long id) {
        log.trace("Starting getById()");
        log.debug("Preparing query");
        log.info("Getting patient id: "+id);
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Không tìm thấy bệnh nhân với ID: " + id
                        ));
        return PatientResponse.builder()
                .id(patient.getId())
                .fullName(patient.getFullName())
                .age(patient.getAge())
                .gender(patient.getGender())
                .phone(patient.getPhone())
                .address(patient.getAddress())
                .build();
    }

    @Override
    public PatientResponse addPatient(PatientRequest request) {
        log.info("Adding patient: {}", request.getFullName());

        if (request.getAge() != null && request.getAge() > 120) {
            log.warn("Patient {} has suspicious age: {}",
                    request.getFullName(), request.getAge());
        }

        Patient patient = Patient.builder()
                .fullName(request.getFullName())
                .age(request.getAge())
                .gender(request.getGender())
                .phone(request.getPhone())
                .address(request.getAddress())
                .build();

        patient = patientRepository.save(patient);

        return PatientResponse.builder()
                .id(patient.getId())
                .fullName(patient.getFullName())
                .age(patient.getAge())
                .gender(patient.getGender())
                .phone(patient.getPhone())
                .address(patient.getAddress())
                .build();
    }
}
