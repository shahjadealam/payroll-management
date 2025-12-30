package com.mashreq.payrollmanagement.dto;

import com.mashreq.payrollmanagement.enums.AccountType;
import com.mashreq.payrollmanagement.model.BankDetails;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class BankDetailsDto {
    private String bankName;
    private String branch;
    private AccountType accountType;
    private String accountNumber;
    @Pattern(regexp = "^[A-Z]{4}0[A-Z0-9]{6}$")
    private String ifscCode;

    public static BankDetails mapDtoToEmployeeBankDetails(BankDetailsDto dto) {
        BankDetails entity = new BankDetails();
        entity.setBankName(dto.getBankName());
        entity.setBranch(dto.getBranch());
        entity.setAccountType(dto.getAccountType().name());
        entity.setAccountNumber(dto.getAccountNumber());
        entity.setIfscCode(dto.getIfscCode());
        return entity;
    }

    public static BankDetails mapDtoToBankDetails(BankDetailsDto dto) {
        if (dto == null) {
            throw new RuntimeException("Bank details are required");
        }
        BankDetails entity = new BankDetails();
        entity.setBankName(dto.getBankName());
        entity.setBranch(dto.getBranch());
        entity.setAccountType(dto.getAccountType().name());
        entity.setAccountNumber(dto.getAccountNumber());
        entity.setIfscCode(dto.getIfscCode());
        return entity;
    }
}