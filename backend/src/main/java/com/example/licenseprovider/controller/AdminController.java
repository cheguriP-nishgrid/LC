package com.example.licenseprovider.controller;

import com.example.licenseprovider.dto.AdminCheckResponse;
import com.example.licenseprovider.dto.AdminProfileResponse;
import com.example.licenseprovider.dto.AdminRegistrationRequest;
import com.example.licenseprovider.dto.LoginRequest;
import com.example.licenseprovider.dto.LoginResponse;
import com.example.licenseprovider.service.AdminService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @GetMapping("/check")
    public ResponseEntity<AdminCheckResponse> checkAdminExists() {
        return ResponseEntity.ok(adminService.checkAdminExists());
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<AdminProfileResponse> registerAdmin(@Valid @RequestBody AdminRegistrationRequest request) {
        AdminProfileResponse response = adminService.register(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> loginAdmin(@Valid @RequestBody LoginRequest request) {
        LoginResponse response = adminService.login(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/profile")
    public ResponseEntity<AdminProfileResponse> getAdminProfile(Principal principal) {
        AdminProfileResponse response = adminService.getProfile(principal.getName());
        return ResponseEntity.ok(response);
    }
}