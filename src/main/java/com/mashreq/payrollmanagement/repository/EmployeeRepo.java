package com.mashreq.payrollmanagement.repository;

import com.mashreq.payrollmanagement.model.BankDetails;
import com.mashreq.payrollmanagement.model.Employee;
import com.mashreq.payrollmanagement.model.IdentityDetails;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.List;

@Service
@Slf4j
public class EmployeeRepo {

    @Autowired
    EntityManager entityManager;

   // @Transactional(readOnly = true)
    public List<Employee> searchByIdentityOrAccount(String identityNum, String accountNum) {
        log.info("Search employee by identity number {}, account number {}", identityNum, accountNum);
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Employee> cq = cb.createQuery(Employee.class);
        Root<Employee> employee = cq.from(Employee.class);

        // Join with identityDetails and bankDetails
        Join<Employee, IdentityDetails> identityJoin = employee.join("identityDetails", JoinType.LEFT);
        Join<Employee, BankDetails> bankJoin = employee.join("bankDetails", JoinType.LEFT);

        // Build predicates
        Predicate aadhaarMatch = cb.equal(cb.lower(identityJoin.get("aadhaarNumber")), identityNum.toLowerCase());
        Predicate passportMatch = cb.equal(identityJoin.get("passportNumber"), identityNum.toLowerCase());
        Predicate accountMatch = cb.equal(cb.lower(bankJoin.get("accountNumber")), accountNum.toLowerCase());

        // Combine with OR
        cq.select(employee).where(cb.or(aadhaarMatch, passportMatch, accountMatch));
        log.info("Search by Identity or Account Final Query {}", cq.toString());
        TypedQuery<Employee> query = entityManager.createQuery(cq);
        return query.getResultList();
    }

}
