package com.mashreq.payrollmanagement.dto;

import org.springframework.web.multipart.MultipartFile;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class EmployeeRequestDto {
    @NotBlank
    private String name;

   // @NotBlank
    Long employerId;

    @Valid
    private IdentityDetailsDto identityDetails;

    @Valid
    private BankDetailsDto bankDetails;
}