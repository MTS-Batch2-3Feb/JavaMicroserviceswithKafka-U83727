package com.microservices.patient.service;

import com.microservices.patient.dto.DoctorDTO;
import com.microservices.patient.dto.PatientResponseDTO;
import com.microservices.patient.entity.Patient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

/**
 * Patient Service Layer
 * Handles business logic and inter-service communication
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PatientService {
    
    private final RestTemplate restTemplate;
    private final Map<Long, Patient> patients = new HashMap<>();
    
    @Value("${doctor.service.url}")
    private String doctorServiceUrl;
    
    public PatientService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
        
        // Initialize with sample data
        patients.put(1L, Patient.builder()
                .patientId(1L)
                .patientName("Amit")
                .age(35)
                .gender("Male")
                .phone("9876543210")
                .doctorId(201L)
                .appointmentDate("2026-06-01")
                .appointmentTime("10:00 AM")
                .build());
        
        patients.put(2L, Patient.builder()
                .patientId(2L)
                .patientName("Kavita")
                .age(28)
                .gender("Female")
                .phone("9876543211")
                .doctorId(202L)
                .appointmentDate("2026-06-02")
                .appointmentTime("11:00 AM")
                .build());
        
        patients.put(3L, Patient.builder()
                .patientId(3L)
                .patientName("Rahul")
                .age(42)
                .gender("Male")
                .phone("9876543212")
                .doctorId(203L)
                .appointmentDate("2026-06-03")
                .appointmentTime("9:00 AM")
                .build());
        
        patients.put(4L, Patient.builder()
                .patientId(4L)
                .patientName("Priya")
                .age(5)
                .gender("Female")
                .phone("9876543213")
                .doctorId(204L)
                .appointmentDate("2026-06-04")
                .appointmentTime("2:00 PM")
                .build());
    }
    
    public PatientResponseDTO getPatientWithDoctor(Long patientId) {
        Patient patient = patients.get(patientId);
        
        if (patient == null) {
            return null;
        }
        
        // Call Doctor Service to get doctor details
        log.info("Calling Doctor Service for doctor ID: {}", patient.getDoctorId());
        
        DoctorDTO doctor = null;
        try {
            String url = doctorServiceUrl + "/doctors/" + patient.getDoctorId();
            doctor = restTemplate.getForObject(url, DoctorDTO.class);
            log.info("Doctor details fetched successfully");
        } catch (Exception e) {
            log.error("Error calling Doctor Service: {}", e.getMessage());
        }
        
        // Build response DTO
        return PatientResponseDTO.builder()
                .patientId(patient.getPatientId())
                .patientName(patient.getPatientName())
                .age(patient.getAge())
                .gender(patient.getGender())
                .phone(patient.getPhone())
                .appointmentDate(patient.getAppointmentDate())
                .appointmentTime(patient.getAppointmentTime())
                .doctorName(doctor != null ? doctor.getDoctorName() : "Unknown")
                .specialization(doctor != null ? doctor.getSpecialization() : "Unknown")
                .experience(doctor != null ? doctor.getExperience() : 0)
                .consultationFee(doctor != null ? doctor.getConsultationFee() : 0.0)
                .build();
    }
}
