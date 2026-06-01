package com.microservices.patient.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Doctor DTO for inter-service communication
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DoctorDTO {
    private Long doctorId;
    private String doctorName;
    private String specialization;
    private Integer experience;
    private String availableTime;
    private Double consultationFee;
}
