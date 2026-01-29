package com.example.licenseprovider.service;

import com.example.licenseprovider.dto.LicenseLogDto;
import com.example.licenseprovider.models.LicenseLog;
import com.example.licenseprovider.repositories.LicenseLogRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LogService {

    @Autowired
    private LicenseLogRepository licenseLogRepository;

    @Transactional(readOnly = true)
    public List<LicenseLogDto> getAllLogs() {
        // Find all logs, sort by newest first
        return licenseLogRepository.findAll(Sort.by(Sort.Direction.DESC, "timestamp"))
                .stream()
                .map(this::mapEntityToDto)
                .collect(Collectors.toList());
    }

    private LicenseLogDto mapEntityToDto(LicenseLog log) {
        LicenseLogDto dto = new LicenseLogDto();
        BeanUtils.copyProperties(log, dto);
        return dto;
    }
}