package com.example.licenseprovider.repositories;

import com.example.licenseprovider.models.LicenseLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LicenseLogRepository extends JpaRepository<LicenseLog, Long> {
}