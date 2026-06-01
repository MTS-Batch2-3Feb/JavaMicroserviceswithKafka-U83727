package com.microservices.patient.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Patient Response DTO with Doctor Details
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatientResponseDTO {
    private Long patientId;
    private String patientName;
    private Integer age;
    private String gender;
    private String phone;
    private String appointmentDate;
    private String appointmentTime;
    private String doctorName;
    private String specialization;
    private Integer experience;
    private Double consultationFee;
}
