package com.mashreq.payrollmanagement.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.math.BigDecimal;

@Entity
@Table(name = "salary_contracts")
@Data
public class SalaryContract {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id")
    private Employee employee;

    private BigDecimal baseSalary;
    private int allowedLeavesPerMonth = 2;
    private LocalDate startDate = LocalDate.now();
    private boolean eligibleForBonus = true;
}