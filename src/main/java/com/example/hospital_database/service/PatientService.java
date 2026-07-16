package com.example.hospital_database.service;

import com.example.hospital_database.dto.request.PatientRequest;
import com.example.hospital_database.dto.response.PatientResponse;
import com.example.hospital_database.model.Patient;

public interface PatientService {
    PatientResponse getById(Long id);

    PatientResponse addPatient(PatientRequest request);
}
