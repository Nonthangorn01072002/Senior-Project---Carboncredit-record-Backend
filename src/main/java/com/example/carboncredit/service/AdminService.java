package com.example.carboncredit.service;

import com.example.carboncredit.dto.AdminLoginRequestDTO;
import com.example.carboncredit.model.Admin;

public interface AdminService {
    Admin loginAdmin (AdminLoginRequestDTO adminLoginRequestDTO) throws Exception;
}
