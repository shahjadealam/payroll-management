package com.mashreq.payrollmanagement.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "employer")
@Data
public class Employer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String organizationName;

    @Column(nullable = false, length = 16)
    private String orgRegistrationNumber;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "address_id")
    private Address address;

    @Column(nullable = false)
    private String employerName;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "identity_id")
    private IdentityDetails identityDetails;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "contact_id")
    private ContactDetails contactDetails;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "bank_id")
    private BankDetails bankDetails;

    private LocalDateTime createdAt = LocalDateTime.now();

    @OneToMany(mappedBy = "employer", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Employee> employees = new java.util.ArrayList<>();

    // For JWT: password hash (use BCrypt in service)
    //private String password;

    // Convenience method to get email
    public String getEmail() {
        return contactDetails != null ? contactDetails.getEmail() : null;
    }
}