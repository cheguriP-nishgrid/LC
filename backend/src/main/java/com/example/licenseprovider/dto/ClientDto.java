package com.example.licenseprovider.dto;

import com.example.licenseprovider.models.Client.ClientStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ClientDto {

    private Long id;
    private String clientCode;

    @NotBlank(message = "Full Name is required")
    private String fullName;

    @NotBlank(message = "Company Name is required")
    private String companyName;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotNull(message = "Status is required")
    private ClientStatus status;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}