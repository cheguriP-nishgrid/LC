package com.example.licenseprovider.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LicenseErrorResponse {
    private String error;
    private String status;
}