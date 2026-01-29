package com.example.licenseprovider.dto;

import com.example.licenseprovider.models.LicenseLog.ValidationStatus;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class LicenseLogDto {
    private Long id;
    private String licenseKey;
    private String clientIp;
    private ValidationStatus validationStatus;
    private String message;
    private LocalDateTime timestamp;
}