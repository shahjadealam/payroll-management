package com.mashreq.payrollmanagement.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class EmployerRegisterRequestDto {
    @NotBlank
    private String organizationName;

    @NotBlank
    @Size(min = 16, max = 16)
    private String orgRegistrationNumber;

    @Valid
    private AddressDto address;

    @NotBlank
    private String employerName;

    @Valid
    private IdentityDetailsDto identityDetails;

    @Valid
    private ContactDetailsDto contactDetails;

    @Valid
    private BankDetailsDto bankDetails;

}
