package com.mashreq.payrollmanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.EqualsAndHashCode;
@Entity
@Table(name = "contact_details")
@Data
@EqualsAndHashCode(exclude = "employer")
public class ContactDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Pattern(regexp = "^[+]?[1-9]\\d{1,14}$", message = "Invalid mobile format")
    private String mobileNumber;

    @Email(message = "Invalid email")
    private String email;
    @OneToOne(mappedBy = "contactDetails", fetch = FetchType.LAZY)
    private Employer employer;
}