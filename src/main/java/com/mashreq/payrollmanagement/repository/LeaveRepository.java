package com.mashreq.payrollmanagement.repository;

import com.mashreq.payrollmanagement.model.Leave;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface LeaveRepository extends JpaRepository<Leave, Long> {
    List<Leave> findByEmployeeIdOrderByLeaveDateDesc(Long employeeId);

    @Query("SELECT COUNT(l) FROM Leave l WHERE l.employee.id = :employeeId " +
            "AND FUNCTION('MONTH', l.leaveDate) = :month AND FUNCTION('YEAR', l.leaveDate) = :year")
    long countLeavesInMonth(@Param("employeeId") Long employeeId, @Param("month") int month, @Param("year") int year);

    @Query("SELECT COUNT(l) FROM Leave l WHERE l.employee.id = :employeeId " +
            "AND l.leaveDate BETWEEN :startDate AND :endDate")
    long countQuarterlyLeaves(@Param("employeeId") Long employeeId, @Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
}
