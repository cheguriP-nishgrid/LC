package com.example.licenseprovider.controller;

import com.example.licenseprovider.dto.LicenseLogDto;
import com.example.licenseprovider.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/logs")
public class LogController {

    @Autowired
    private LogService logService;


    @GetMapping
    public ResponseEntity<List<LicenseLogDto>> getAllLogs() {
        List<LicenseLogDto> logs = logService.getAllLogs();
        return ResponseEntity.ok(logs);
    }
}