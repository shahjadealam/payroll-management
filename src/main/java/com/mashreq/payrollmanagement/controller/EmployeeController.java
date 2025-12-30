package com.mashreq.payrollmanagement.controller;

import com.mashreq.payrollmanagement.dto.EmployeeRequestDto;
import com.mashreq.payrollmanagement.dto.EmployeeResponseDto;
import com.mashreq.payrollmanagement.service.EmployeeServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * Controller for employee management.
 */
@RestController
@RequestMapping("/api/payrollmanagement/employee")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeServiceImpl employeeService;

    /**
     * Registers a new employee.
     *
     * @param dto Employee registration request DTO
     * @return Registered employee details (without sensitive info)
     */
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> registerEmployee(@RequestPart("employee") @Valid EmployeeRequestDto dto,
                                              @RequestPart("file") MultipartFile file) {
        try {
            EmployeeResponseDto response = employeeService.addEmployee(dto, file);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    @GetMapping("/{id}")
    public EmployeeResponseDto fetchByid(@PathVariable Long id){
        return employeeService.getById(id);
    }

    @GetMapping
    public List<EmployeeResponseDto> viewEmployees(){
           return employeeService.viewEmployees();
    }

    @GetMapping("/search")
    public List<EmployeeResponseDto> search(@RequestParam(required = false) String accountNumber,
        @RequestParam(required = false) String identityNumber){
        return employeeService.searchEmployees(identityNumber, accountNumber);

    }

    // Simple error response class
    public static class ErrorResponse {
        private String error;

        public ErrorResponse(String error) {
            this.error = error;
        }
        public String getError() { return error; }
        public void setError(String error) { this.error = error; }
    }
}
