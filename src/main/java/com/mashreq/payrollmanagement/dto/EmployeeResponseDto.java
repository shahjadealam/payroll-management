package com.mashreq.payrollmanagement.dto;

import com.mashreq.payrollmanagement.enums.AccountType;
import com.mashreq.payrollmanagement.model.BankDetails;
import com.mashreq.payrollmanagement.model.Employee;
import com.mashreq.payrollmanagement.model.IdentityDetails;
import lombok.Data;

@Data
public class EmployeeResponseDto {
    private Long id;
    private String name;
    private IdentityDetailsDto identityDetails;
    private BankDetailsDto bankDetails;

    public static EmployeeResponseDto mapEntityToEmployeeResponse(Employee entity) {
        EmployeeResponseDto dto = new EmployeeResponseDto();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setIdentityDetails(mapEntityToIdentityDto(entity.getIdentityDetails()));
        dto.setBankDetails(mapEntityToBankDto(entity.getBankDetails()));
        return dto;
    }

    private static IdentityDetailsDto mapEntityToIdentityDto(IdentityDetails entity) {

        IdentityDetailsDto dto = new IdentityDetailsDto();
        dto.setAadhaarNumber(entity.getAadhaarNumber());
        dto.setPassportNumber(entity.getPassportNumber());
        dto.setDocumentPath(entity.getDocumentPath());
        return dto;
    }

    private static BankDetailsDto mapEntityToBankDto(BankDetails entity) {
        BankDetailsDto dto = new BankDetailsDto();
        dto.setBankName(entity.getBankName());
        dto.setBranch(entity.getBranch());
        dto.setAccountType(AccountType.valueOf(entity.getAccountType()));
        dto.setAccountNumber(entity.getAccountNumber());
        dto.setIfscCode(entity.getIfscCode());
        return dto;
    }
}