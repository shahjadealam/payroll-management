package com.mashreq.payrollmanagement.controller;


import com.mashreq.payrollmanagement.dto.EmployerRegisterRequestDto;
import com.mashreq.payrollmanagement.dto.EmployerResponseDto;
import com.mashreq.payrollmanagement.service.EmployerServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller for employer registration and profile management.
 * Registration is public; other endpoints require JWT authentication.
 */
@RestController
@RequestMapping("/api/payrollmanagement/employer")
@RequiredArgsConstructor
public class EmployerController {
    private final EmployerServiceImpl employerService;

    /**
     * Registers a new employer.
     * Validates the request DTO and delegates to service.
     *
     * @param dto The registration request body.
     * @return ResponseEntity with EmployerResponseDto (201 Created) on success.
     */
    @PostMapping("/register")
    public ResponseEntity<EmployerResponseDto> register(@Valid @RequestBody EmployerRegisterRequestDto dto) {
            EmployerResponseDto response = employerService.register(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/hello")
    public String sayHi(){
        return "Hello from payrollmanagement";
    }

}
