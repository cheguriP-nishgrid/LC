package com.example.licenseprovider.service;

import lombok.Getter;

@Getter
public class ValidationException extends RuntimeException {
    private final String status;

    public ValidationException(String message, String status) {
        super(message);
        this.status = status;
    }

}