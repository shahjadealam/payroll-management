package com.mashreq.payrollmanagement.controller;

import com.mashreq.payrollmanagement.util.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    @GetMapping("/login")
    public ResponseEntity<?> login(@RequestParam String username) {
            final String token = JwtUtil.generateToken(username);
            return ResponseEntity.ok(token);
    }

}
