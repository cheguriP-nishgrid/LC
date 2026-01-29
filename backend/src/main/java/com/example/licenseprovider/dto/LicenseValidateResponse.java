package com.example.licenseprovider.dto;

import lombok.Builder;
import lombok.Data;


@Data
@Builder
public class LicenseValidateResponse {
    private String uniqueId;
    private String licenseKey;
    private String systemId;
    private String fullName;
    private String companyName;
    private String emailAddress;
    private String startDate;
    private String endDate;
}