package com.mashreq.payrollmanagement.dto;

import com.mashreq.payrollmanagement.model.ContactDetails;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class ContactDetailsDto {
    @Pattern(regexp = "^[+]?[1-9]\\d{1,14}$")
    private String mobileNumber;
    @Email
    private String email;

    public static ContactDetails mapDtoToContactDetails(ContactDetailsDto dto) {
        if (dto == null) {
            throw new RuntimeException("Contact details are required");
        }
        ContactDetails entity = new ContactDetails();
        entity.setMobileNumber(dto.getMobileNumber());  // Assumes E.164 format from validation
        entity.setEmail(dto.getEmail());  // Assumes valid email from validation
        return entity;
    }
}
