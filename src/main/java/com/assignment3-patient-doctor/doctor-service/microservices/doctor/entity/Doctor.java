package com.microservices.doctor.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Doctor Entity
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Doctor {
    private Long doctorId;
    private String doctorName;
    private String specialization;
    private Integer experience; // in years
    private String availableTime;
    private Double consultationFee;
}
