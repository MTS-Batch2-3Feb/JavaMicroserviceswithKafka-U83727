package com.microservices.patient.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Patient Entity
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Patient {
    private Long patientId;
    private String patientName;
    private Integer age;
    private String gender;
    private String phone;
    private Long doctorId;
    private String appointmentDate;
    private String appointmentTime;
}
