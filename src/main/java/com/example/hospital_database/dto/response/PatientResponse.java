package com.example.hospital_database.dto.response;

import jakarta.persistence.Column;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class PatientResponse {
    private Long id;
    private String fullName;
    private Integer age;
    private String gender;
    private String phone;
    private String address;
}
