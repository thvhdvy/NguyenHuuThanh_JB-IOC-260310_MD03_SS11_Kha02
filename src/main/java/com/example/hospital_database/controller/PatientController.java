package com.example.hospital_database.controller;

import com.example.hospital_database.dto.request.PatientRequest;
import com.example.hospital_database.dto.response.ApiResponse;
import com.example.hospital_database.dto.response.PatientResponse;
import com.example.hospital_database.model.Patient;
import com.example.hospital_database.service.PatientService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/patients")
public class PatientController {

    @Autowired
    private PatientService patientService;

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PatientResponse>> getPatient(@PathVariable Long id) {
        return ResponseEntity.ok(new ApiResponse<>(true, "patient found", patientService.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<PatientResponse>> createPatient(@RequestBody PatientRequest request)
    {
        return ResponseEntity.ok(new ApiResponse<>(true, "patient created", patientService.addPatient(request)));
    }
}
