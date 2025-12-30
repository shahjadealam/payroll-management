package com.mashreq.payrollmanagement.service;

import com.mashreq.payrollmanagement.dto.*;
//import com.mashreq.payrollmanagement.dto.UpdateEmployerDto;
import com.mashreq.payrollmanagement.exception.InvalidDataException;
import com.mashreq.payrollmanagement.model.*;
import com.mashreq.payrollmanagement.repository.EmployerRepository;
import lombok.RequiredArgsConstructor;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static com.mashreq.payrollmanagement.dto.AddressDto.mapDtoToAddress;
import static com.mashreq.payrollmanagement.dto.BankDetailsDto.mapDtoToBankDetails;
import static com.mashreq.payrollmanagement.dto.ContactDetailsDto.mapDtoToContactDetails;
import static com.mashreq.payrollmanagement.dto.EmployerResponseDto.mapEntityToEmployerResponse;
import static com.mashreq.payrollmanagement.dto.IdentityDetailsDto.createIdentityDetails;

/**
 * Service for managing employer profiles and registration.
 * Scoped to authenticated employer for profile operations.
 */
@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class EmployerServiceImpl {
    private final EmployerRepository employerRepository;
   // private final PasswordEncoder passwordEncoder;  // Injected via BCryptPasswordEncoder bean

    /**
     * Registers a new employer.
     * Validates org registration number (exactly 16 chars, unique).
     * Formats/validates nested fields (mobile, email, IFSC, Aadhaar/Passport).
     * Hashes password and creates nested entities.
     *
     * @param dto The registration request DTO.
     * @return EmployerResponseDto with the registered employer details (no password).
     * @throws InvalidDataException if org reg invalid/duplicate, invalid identity type, or other validation errors.
     */
    public EmployerResponseDto register(EmployerRegisterRequestDto dto) {
        log.info("Registering new employer with orgRegNum={} and organizationName={}",
                dto.getOrgRegistrationNumber(), dto.getOrganizationName());
        // Validate org registration number
        String orgRegNum = dto.getOrgRegistrationNumber();
        if (orgRegNum == null || orgRegNum.length() != 16) {
            log.warn("Invalid organization registration number provided: {}", orgRegNum);
            throw new InvalidDataException("Organization registration number must be exactly 16 characters");
        }
        if (employerRepository.existsByOrgRegistrationNumber(orgRegNum)) {
            log.warn("Duplicate organization registration number: {}", orgRegNum);
            throw new InvalidDataException("Organization registration number already exists");
        }

        // Create nested entities
        Address address = mapDtoToAddress(dto.getAddress());
        ContactDetails contact = mapDtoToContactDetails(dto.getContactDetails());
        BankDetails bank = mapDtoToBankDetails(dto.getBankDetails());
        IdentityDetails identity = createIdentityDetails(dto.getIdentityDetails());
        log.debug("Mapped nested entities for employer: address={}, contact={}, bank={}", address, contact, bank);

        // Create employer entity
        Employer employer = new Employer();
        employer.setOrganizationName(dto.getOrganizationName());
        employer.setOrgRegistrationNumber(orgRegNum);
        employer.setAddress(address);
        employer.setEmployerName(dto.getEmployerName());
        employer.setIdentityDetails(identity);
        employer.setContactDetails(contact);
        employer.setBankDetails(bank);
       // employer.setPassword(passwordEncoder.encode(dto.getPassword()));  // Hash password

        // Save and return response
        Employer saved = employerRepository.save(employer);
        log.info("Employer registered successfully with id={} and orgRegNum={}", saved.getId(), saved.getOrgRegistrationNumber());
        return mapEntityToEmployerResponse(saved);
    }













//    /**
//     * Retrieves the employer profile for the authenticated employer.
//     *
//     * @param employerId The ID of the employer (from JWT token).
//     * @return EmployerResponseDto with profile details.
//     * @throws RuntimeException if employer not found.
//     */
//    public EmployerResponseDto getEmployerProfile(Long employerId) {
//        Employer employer = employerRepository.findById(employerId)
//                .orElseThrow(() -> new RuntimeException("Employer not found with ID: " + employerId));
//
//        return mapEntityToEmployerResponse(employer);
//    }
//
//    /**
//     * Updates the employer profile (non-sensitive fields only).
//     * Validates email uniqueness if changed. Immutable fields (org reg, identity) are not updated.
//     *
//    // * @param employerId The ID of the employer (from JWT token).
//     * @param dto The update DTO.
//     * @return Updated EmployerResponseDto.
//     * @throws RuntimeException if employer not found, access denied, or email already exists.
//     */
///*
//    public EmployerResponseDto updateEmployerProfile(Long employerId, UpdateEmployerDto dto) {
//        Employer employer = employerRepository.findById(employerId)
//                .orElseThrow(() -> new RuntimeException("Employer not found with ID: " + employerId));
//
//        // Scope check
//        if (!employer.getId().equals(employerId)) {
//            throw new RuntimeException("Access denied: Cannot update another employer's profile");
//        }
//
//        // Update basic fields
//        employer.setOrganizationName(dto.getOrganizationName());
//        employer.setEmployerName(dto.getEmployerName());
//
//        // Update nested entities if provided
//        if (dto.getAddress() != null) {
//            Address address = mapDtoToAddress(dto.getAddress());
//            if (employer.getAddress() != null) {
//                address.setId(employer.getAddress().getId()); // Preserve ID for update
//            }
//            employer.setAddress(address);
//        }
//
//        if (dto.getContactDetails() != null) {
//            ContactDetails contact = mapDtoToContactDetails(dto.getContactDetails());
//            if (employer.getContactDetails() != null) {
//                contact.setId(employer.getContactDetails().getId()); // Preserve ID
//            }
//            // Check email uniqueness if changed
//            String newEmail = contact.getEmail();
//            if (!newEmail.equals(employer.getContactDetails().getEmail())) {
//                if (employerRepository.findByContactDetailsEmail(newEmail).isPresent()) {
//                    throw new RuntimeException("Email already in use by another employer");
//                }
//            }
//            employer.setContactDetails(contact);
//        }
//
//        if (dto.getBankDetails() != null) {
//            BankDetails bank = mapDtoToBankDetails(dto.getBankDetails());
//            if (employer.getBankDetails() != null) {
//                bank.setId(employer.getBankDetails().getId()); // Preserve ID
//            }
//            employer.setBankDetails(bank);
//        }
//
//        // Save and return updated response
//        Employer updated = employerRepository.save(employer);
//        return mapEntityToEmployerResponse(updated);
//    }
//*/

}
