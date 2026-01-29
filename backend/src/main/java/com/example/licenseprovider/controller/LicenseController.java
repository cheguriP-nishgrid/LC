package com.example.licenseprovider.controller;

import com.example.licenseprovider.dto.LicenseDto;
import com.example.licenseprovider.dto.LicenseGenerateRequest;
import com.example.licenseprovider.service.LicenseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/licenses")
public class LicenseController {

    @Autowired
    private LicenseService licenseService;

    @PostMapping("/generate")
    public ResponseEntity<LicenseDto> generateLicense(@Valid @RequestBody LicenseGenerateRequest request, Principal principal) {

        LicenseDto license = licenseService.generateLicense(request, principal.getName());
        return new ResponseEntity<>(license, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<LicenseDto>> getAllLicenses() {
        return ResponseEntity.ok(licenseService.getAllLicenses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LicenseDto> getLicenseById(@PathVariable Long id) {
        return ResponseEntity.ok(licenseService.getLicenseById(id));
    }
}