package com.example.licenseprovider.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AdminCheckResponse {
    private boolean exists;
}