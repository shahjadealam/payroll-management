package com.mashreq.payrollmanagement.dto;

import ch.qos.logback.core.util.StringUtil;
import com.mashreq.payrollmanagement.exception.InvalidDataException;
import com.mashreq.payrollmanagement.model.IdentityDetails;
import lombok.Data;

@Data
public class IdentityDetailsDto {
    private String passportNumber;
    private String aadhaarNumber;
    private String documentPath;  // For response


    public static IdentityDetails createIdentityDetails(IdentityDetailsDto dto) {
        if(StringUtil.isNullOrEmpty(dto.getAadhaarNumber()) && StringUtil.isNullOrEmpty(dto.getPassportNumber())){
            throw new InvalidDataException("Invalid identity number.");
        }
        IdentityDetails entity = new IdentityDetails();
        entity.setAadhaarNumber(dto.getAadhaarNumber());
        entity.setPassportNumber(dto.getPassportNumber());
        entity.setDocumentPath(dto.getDocumentPath());
        return entity;
    }
}