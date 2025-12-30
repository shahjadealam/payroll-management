package com.mashreq.payrollmanagement.repository;

import com.mashreq.payrollmanagement.model.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {


    @Query("SELECT e FROM Employee e " +
            "LEFT JOIN e.identityDetails id " +
            "LEFT JOIN e.bankDetails bd " +
            "WHERE (LOWER(id.aadhaarNumber) = LOWER(:identityNum) " +
            "OR id.passportNumber = :identityNum " +
            "OR LOWER(bd.accountNumber) = LOWER(:accountNum))")
// use criteria ,  not use sql
    List<Employee> searchByIdentityOrAccount(
            @Param("identityNum") String identityNum,
            @Param("accountNum") String accountNum);

 /*   @Query("SELECT e FROM Employee e LEFT JOIN e.leaves l WHERE e.employer.id = :employerId " +
            "AND YEAR(l.leaveDate) = :year AND MONTH(l.leaveDate) BETWEEN :monthStart AND :monthEnd " +
            "GROUP BY e.id ORDER BY COUNT(l) ASC, e.joinDate ASC")
    List<Employee> findEmployeesForBonus(@Param("employerId") Long employerId,
                                         @Param("year") int year,
                                         @Param("monthStart") int monthStart,
                                         @Param("monthEnd") int monthEnd);*/
}
