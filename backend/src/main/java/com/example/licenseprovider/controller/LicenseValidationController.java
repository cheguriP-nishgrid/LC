package com.example.licenseprovider.controller;

import com.example.licenseprovider.dto.LicenseErrorResponse;
import com.example.licenseprovider.dto.LicenseValidateRequest;
import com.example.licenseprovider.dto.LicenseValidateResponse;
import com.example.licenseprovider.service.LicenseValidationService;
import com.example.licenseprovider.service.ValidationException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/licenses")
public class LicenseValidationController {

    @Autowired
    private LicenseValidationService validationService;


    @PostMapping("/validate")
    public ResponseEntity<LicenseValidateResponse> validateLicense(
            @Valid @RequestBody LicenseValidateRequest request,
            HttpServletRequest httpServletRequest) {

        LicenseValidateResponse response = validationService.validateLicense(request, httpServletRequest);
        return ResponseEntity.ok(response);
    }


    @ExceptionHandler(ValidationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public LicenseErrorResponse handleValidationException(ValidationException ex) {
        return new LicenseErrorResponse(ex.getMessage(), ex.getStatus());
    }
}