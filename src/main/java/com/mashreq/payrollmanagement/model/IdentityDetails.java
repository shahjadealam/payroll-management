package com.mashreq.payrollmanagement.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class IdentityDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String aadhaarNumber;
    private String passportNumber;
    private String documentPath;
}
