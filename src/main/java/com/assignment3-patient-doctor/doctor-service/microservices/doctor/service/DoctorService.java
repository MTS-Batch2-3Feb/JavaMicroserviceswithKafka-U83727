package com.microservices.doctor.service;

import com.microservices.doctor.entity.Doctor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * Doctor Service Layer
 */
@Service
public class DoctorService {
    
    private final Map<Long, Doctor> doctors = new HashMap<>();
    
    public DoctorService() {
        // Initialize with sample data
        doctors.put(201L, Doctor.builder()
                .doctorId(201L)
                .doctorName("Dr. Rajesh")
                .specialization("Cardiologist")
                .experience(15)
                .availableTime("9:00 AM - 5:00 PM")
                .consultationFee(1500.0)
                .build());
        
        doctors.put(202L, Doctor.builder()
                .doctorId(202L)
                .doctorName("Dr. Priya Sharma")
                .specialization("Dermatologist")
                .experience(10)
                .availableTime("10:00 AM - 6:00 PM")
                .consultationFee(1200.0)
                .build());
        
        doctors.put(203L, Doctor.builder()
                .doctorId(203L)
                .doctorName("Dr. Amit Kumar")
                .specialization("Orthopedic")
                .experience(12)
                .availableTime("8:00 AM - 4:00 PM")
                .consultationFee(1300.0)
                .build());
        
        doctors.put(204L, Doctor.builder()
                .doctorId(204L)
                .doctorName("Dr. Sneha Reddy")
                .specialization("Pediatrician")
                .experience(8)
                .availableTime("9:00 AM - 3:00 PM")
                .consultationFee(1000.0)
                .build());
    }
    
    public Doctor getDoctorById(Long id) {
        return doctors.get(id);
    }
}
