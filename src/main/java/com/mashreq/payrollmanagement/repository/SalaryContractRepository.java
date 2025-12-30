package com.mashreq.payrollmanagement.repository;

import com.mashreq.payrollmanagement.model.SalaryContract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface SalaryContractRepository extends JpaRepository<SalaryContract, Long> {
    List<SalaryContract> findByEmployeeIdOrderByStartDateDesc(Long employeeId);

    Optional<SalaryContract> findTopByEmployeeIdOrderByStartDateDesc(Long employeeId);
}
