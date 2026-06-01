package com.microservices.patient.controller;

import com.microservices.patient.dto.PatientResponseDTO;
import com.microservices.patient.service.PatientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Patient REST Controller
 */
@Slf4j
@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {
    
    private final PatientService patientService;
    
    @GetMapping("/{id}")
    public ResponseEntity<PatientResponseDTO> getPatientById(@PathVariable Long id) {
        log.info("Fetching patient with ID: {}", id);
        
        PatientResponseDTO patient = patientService.getPatientWithDoctor(id);
        
        if (patient == null) {
            log.warn("Patient not found with ID: {}", id);
            return ResponseEntity.notFound().build();
        }
        
        log.info("Patient found: {}", patient.getPatientName());
        return ResponseEntity.ok(patient);
    }
}
