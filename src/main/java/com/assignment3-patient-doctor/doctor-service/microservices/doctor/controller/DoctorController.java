package com.microservices.doctor.controller;

import com.microservices.doctor.entity.Doctor;
import com.microservices.doctor.service.DoctorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Doctor REST Controller
 */
@Slf4j
@RestController
@RequestMapping("/doctors")
@RequiredArgsConstructor
public class DoctorController {
    
    private final DoctorService doctorService;
    
    @GetMapping("/{id}")
    public ResponseEntity<Doctor> getDoctorById(@PathVariable Long id) {
        log.info("Fetching doctor with ID: {}", id);
        
        Doctor doctor = doctorService.getDoctorById(id);
        
        if (doctor == null) {
            log.warn("Doctor not found with ID: {}", id);
            return ResponseEntity.notFound().build();
        }
        
        log.info("Doctor found: {}", doctor.getDoctorName());
        return ResponseEntity.ok(doctor);
    }
}
