package com.mashreq.payrollmanagement.dto;

import com.mashreq.payrollmanagement.enums.AccountType;
import com.mashreq.payrollmanagement.model.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class EmployerResponseDto {
    private Long id;
    private String organizationName;
    private String orgRegistrationNumber;
    private AddressDto address;
    private String employerName;
    private IdentityDetailsDto identityDetails;
    private ContactDetailsDto contactDetails;
    private BankDetailsDto bankDetails;
    private LocalDateTime createdAt;

    public static EmployerResponseDto mapEntityToEmployerResponse(Employer entity) {
        EmployerResponseDto dto = new EmployerResponseDto();
        dto.setId(entity.getId());
        dto.setOrganizationName(entity.getOrganizationName());
        dto.setOrgRegistrationNumber(entity.getOrgRegistrationNumber());
        dto.setEmployerName(entity.getEmployerName());
        dto.setAddress(mapEntityToAddressDto(entity.getAddress()));
        dto.setIdentityDetails(mapEntityToIdentityDto(entity.getIdentityDetails()));
        dto.setContactDetails(mapEntityToContactDto(entity.getContactDetails()));
        dto.setBankDetails(mapEntityToBankDto(entity.getBankDetails()));
        dto.setCreatedAt(entity.getCreatedAt());
        return dto;
    }

    private static AddressDto mapEntityToAddressDto(Address entity) {
        if (entity == null) return null;
        AddressDto dto = new AddressDto();
        dto.setAddressLine1(entity.getAddressLine1());
        dto.setCity(entity.getCity());
        dto.setState(entity.getState());
        dto.setCountry(entity.getCountry());
        dto.setPincode(entity.getPincode());
        return dto;
    }

    private static IdentityDetailsDto mapEntityToIdentityDto(IdentityDetails entity) {
        if (entity == null) return null;
        IdentityDetailsDto dto = new IdentityDetailsDto();
        dto.setAadhaarNumber(entity.getAadhaarNumber());
        dto.setPassportNumber(entity.getPassportNumber());
        dto.setDocumentPath(entity.getDocumentPath());
        return dto;
    }

    private static ContactDetailsDto mapEntityToContactDto(ContactDetails entity) {
        if (entity == null) return null;
        ContactDetailsDto dto = new ContactDetailsDto();
        dto.setMobileNumber(entity.getMobileNumber());
        dto.setEmail(entity.getEmail());
        return dto;
    }

    private static BankDetailsDto mapEntityToBankDto(BankDetails entity) {
        if (entity == null) return null;
        BankDetailsDto dto = new BankDetailsDto();
        dto.setBankName(entity.getBankName());
        dto.setBranch(entity.getBranch());
        dto.setAccountType(AccountType.valueOf(entity.getAccountType()));
        dto.setIfscCode(entity.getIfscCode());
        return dto;
    }
}
