package com.mashreq.payrollmanagement.service;

import ch.qos.logback.core.util.StringUtil;
import com.mashreq.payrollmanagement.dto.EmployeeRequestDto;
import com.mashreq.payrollmanagement.dto.EmployeeResponseDto;
import com.mashreq.payrollmanagement.dto.IdentityDetailsDto;
import com.mashreq.payrollmanagement.exception.InvalidDataException;
import com.mashreq.payrollmanagement.exception.RecordNotFoundException;
import com.mashreq.payrollmanagement.model.BankDetails;
import com.mashreq.payrollmanagement.model.Employee;
import com.mashreq.payrollmanagement.model.Employer;
import com.mashreq.payrollmanagement.model.IdentityDetails;
import com.mashreq.payrollmanagement.repository.EmployeeRepo;
import com.mashreq.payrollmanagement.repository.EmployeeRepository;
import com.mashreq.payrollmanagement.repository.EmployerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import static com.mashreq.payrollmanagement.dto.BankDetailsDto.mapDtoToEmployeeBankDetails;
import static com.mashreq.payrollmanagement.dto.EmployeeResponseDto.mapEntityToEmployeeResponse;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class EmployeeServiceImpl {
    private final EmployeeRepository employeeRepository;
    private final EmployerRepository employerRepository;
    private final EmployeeRepo employeeRepo;
    private static final Path uploadDir = Paths.get("./uploads");

    static {
        try {
            Files.createDirectories(uploadDir);
        } catch (IOException e) {
            throw new InvalidDataException("Failed to create uploads directory", e);
        }
    }

    @CachePut(value = "employeeCache", key = "#dto.id")
    public EmployeeResponseDto addEmployee(EmployeeRequestDto dto, MultipartFile document) {
        log.info("Adding employee: employerId={}, name={}", dto.getEmployerId(), dto.getName());
        Employer employer = employerRepository.findById(dto.getEmployerId())
                .orElseThrow(() -> {
                    log.warn("Employer not found for id={}", dto.getEmployerId());
                    return new RecordNotFoundException("Employer not found");
                });

        IdentityDetails identity = createIdentityDetails(dto.getIdentityDetails());
        if (document != null && !document.isEmpty()) {
            try {
                String fileName = "emp_doc_" + System.currentTimeMillis() + "_" + document.getOriginalFilename();
                Path filePath = uploadDir.resolve(fileName);
                Files.copy(document.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
                identity.setDocumentPath(filePath.toString());
                log.debug("Document uploaded successfully: {}", filePath);
            } catch (IOException e) {
                log.error("Failed to upload document for employee: {}", dto.getName(), e);
                throw new InvalidDataException("Failed to upload document", e);
            }
        } else {
            log.warn("No document uploaded for employee: {}", dto.getName());
            throw new InvalidDataException("Document upload is mandatory");
        }

        BankDetails bank = mapDtoToEmployeeBankDetails(dto.getBankDetails());

        Employee employee = new Employee();
        employee.setName(dto.getName());
        employee.setEmployer(employer);
        employee.setIdentityDetails(identity);
        employee.setBankDetails(bank);

        Employee saved = employeeRepository.save(employee);
        log.info("Employee added successfully with id={}", saved.getId());
        return mapEntityToEmployeeResponse(saved);
    }

    @Cacheable(value = "employeeById", key = "#id")
    public EmployeeResponseDto getById(Long id){
        log.info("Get Employee details by Id {}", id);
        return EmployeeResponseDto.mapEntityToEmployeeResponse(employeeRepository.findById(id).get());
    }
    @Cacheable(value = "employeeList")
    public List<EmployeeResponseDto> viewEmployees() {
        log.info("Fetching list of all employees");
        List<Employee> employees = employeeRepository.findAll();
        if(CollectionUtils.isEmpty(employees)){
            log.warn("No employees found in Db");
            throw new RecordNotFoundException("No Employees found");
        }
        log.debug("Found {} employees", employees.size());
        return employees.stream().map(EmployeeResponseDto::mapEntityToEmployeeResponse).collect(Collectors.toList());
    }

    @Cacheable(value = "employeeSearchCache", key = "T(java.util.Arrays).asList(#identityNum, #accountNum)")
    public List<EmployeeResponseDto> searchEmployees(String identityNum, String accountNum) {
        log.info("Searching employees with identityNum='{}' or accountNum='{}'", identityNum, accountNum);
        if (ObjectUtils.isEmpty(identityNum) && ObjectUtils.isEmpty(accountNum)){
            return Collections.emptyList();
        }
        List<Employee> employees = employeeRepo.searchByIdentityOrAccount(identityNum, accountNum);
        log.debug("Found {} employees matching search criteria", employees.size());
        return employees.stream()
                .map(EmployeeResponseDto::mapEntityToEmployeeResponse)
                .toList();
    }

    private IdentityDetails createIdentityDetails(IdentityDetailsDto dto) {
        if(StringUtil.isNullOrEmpty(dto.getAadhaarNumber()) && StringUtil.isNullOrEmpty(dto.getPassportNumber())){
            log.error("Invalid identity details provided: both Aadhaar and Passport are null/empty");
            throw new InvalidDataException("Invalid identity number.");
        }
        IdentityDetails entity = new IdentityDetails();
            entity.setAadhaarNumber(dto.getAadhaarNumber());
            entity.setPassportNumber(dto.getPassportNumber());
        log.debug("Created IdentityDetails for employee: aadhaar={}, passport={}",
                dto.getAadhaarNumber(), dto.getPassportNumber());
            return entity;
    }

}
