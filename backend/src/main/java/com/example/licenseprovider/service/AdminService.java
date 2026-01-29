package com.example.licenseprovider.service;

import com.example.licenseprovider.dto.*;
import com.example.licenseprovider.models.Admin;
import com.example.licenseprovider.repositories.AdminRepository;
import com.example.licenseprovider.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenProvider tokenProvider;

    public AdminCheckResponse checkAdminExists() {
        return new AdminCheckResponse(adminRepository.count() > 0);
    }

    @Transactional
    public AdminProfileResponse register(AdminRegistrationRequest request) {
        if (adminRepository.count() > 0) {
            throw new IllegalStateException("An admin account already exists.");
        }
        if (adminRepository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("Username is already taken.");
        }
        if (adminRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email is already in use.");
        }

        Admin admin = new Admin();
        admin.setUsername(request.getUsername());
        admin.setEmail(request.getEmail());
        admin.setPassword(passwordEncoder.encode(request.getPassword()));
        admin.setRegistered(true);

        Admin savedAdmin = adminRepository.save(admin);

        return mapAdminToProfileResponse(savedAdmin);
    }

    public LoginResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = tokenProvider.generateToken(authentication);
        return new LoginResponse(jwt);
    }

    public AdminProfileResponse getProfile(String username) {
        Admin admin = adminRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Admin not found"));
        return mapAdminToProfileResponse(admin);
    }

    private AdminProfileResponse mapAdminToProfileResponse(Admin admin) {
        AdminProfileResponse response = new AdminProfileResponse();
        response.setId(admin.getId());
        response.setUsername(admin.getUsername());
        response.setEmail(admin.getEmail());
        response.setCreatedAt(admin.getCreatedAt());
        return response;
    }
}