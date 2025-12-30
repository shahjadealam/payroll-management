package com.mashreq.payrollmanagement.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class SalaryContractRequestDto {
    private BigDecimal baseSalary;
}
