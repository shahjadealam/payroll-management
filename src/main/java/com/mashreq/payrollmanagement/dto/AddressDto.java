package com.mashreq.payrollmanagement.dto;

import com.mashreq.payrollmanagement.model.Address;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AddressDto {
    //@NotBlank
    private String addressLine1;
    @NotBlank
    private String city;
    @NotBlank
    private String state;
    @NotBlank
    private String country;
    @NotBlank
    private String pincode;

    public static Address mapDtoToAddress(AddressDto dto) {
        if (dto == null) {
            throw new RuntimeException("Address is required");
        }
        Address entity = new Address();
        entity.setAddressLine1(dto.getAddressLine1());
        entity.setCity(dto.getCity());
        entity.setState(dto.getState());
        entity.setCountry(dto.getCountry());
        entity.setPincode(dto.getPincode());
        return entity;
    }
}
