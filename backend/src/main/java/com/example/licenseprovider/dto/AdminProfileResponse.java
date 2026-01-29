package com.example.licenseprovider.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class AdminProfileResponse {
    private Long id;
    private String username;
    private String email;
    private LocalDateTime createdAt;
}