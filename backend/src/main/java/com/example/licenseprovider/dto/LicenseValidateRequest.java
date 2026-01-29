package com.example.licenseprovider.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;


@Data
public class LicenseValidateRequest {
    @NotBlank
    private String licenseKey;
    @NotBlank
    private String systemId;
}