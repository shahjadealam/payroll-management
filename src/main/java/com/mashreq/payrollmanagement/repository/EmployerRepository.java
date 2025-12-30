package com.mashreq.payrollmanagement.repository;

import com.mashreq.payrollmanagement.model.Employer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface EmployerRepository extends JpaRepository<Employer, Long> {
    Optional<Employer> findByContactDetailsEmail(String email);
    boolean existsByOrgRegistrationNumber(String orgRegNum);
}
