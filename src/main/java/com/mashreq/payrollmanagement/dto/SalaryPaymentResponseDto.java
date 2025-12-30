package com.mashreq.payrollmanagement.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class SalaryPaymentResponseDto {
    private BigDecimal computedSalary;
    private BigDecimal deductions;  // For extra leaves
    private BigDecimal bonus;  // If applicable
    private String message;
}