package com.example.carboncredit.service;

import com.example.carboncredit.dto.AdminLoginRequestDTO;
import com.example.carboncredit.exception.UserNotFoundException;
import com.example.carboncredit.model.Admin;
import com.example.carboncredit.repository.AdminRepository;
import com.example.carboncredit.repository.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminServiceImpl implements AdminService{
    @Autowired
    private AdminRepository adminRepository;


    @Override
    public Admin loginAdmin(AdminLoginRequestDTO adminLoginRequestDTO) throws Exception {
            String adminUsername = adminLoginRequestDTO.getAdminUsername();
            String password = adminLoginRequestDTO.getPassword();

            Admin admin = adminRepository.getAdminByAdminUsernameEquals(adminUsername);
            if(admin==null || !admin.getPassword().equals(password)){
                throw new UserNotFoundException();
            }

            return admin;
    }
}
