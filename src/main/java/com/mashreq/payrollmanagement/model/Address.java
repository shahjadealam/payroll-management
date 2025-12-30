package com.mashreq.payrollmanagement.model;
import jakarta.persistence.*;
import lombok.Data;
@Entity
@Table(name = "address")
@Data
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String addressLine1;
    private String city;
    private String state;
    private String country;
    private String pincode;
    @OneToOne(mappedBy = "address", fetch = FetchType.LAZY)
    private Employer employer;  // Bidirectional, optional for Employee if needed
}
