package com.example.carboncredit.repository;

import com.example.carboncredit.model.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Admin, Integer> {
    Admin getAdminByAdminUsernameEquals (String adminUsername);
}
