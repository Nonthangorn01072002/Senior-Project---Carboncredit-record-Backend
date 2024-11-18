package com.example.carboncredit.controller;

import com.example.carboncredit.dto.AdminLoginRequestDTO;
import com.example.carboncredit.dto.ResponseObj;
import com.example.carboncredit.exception.UserNotFoundException;
import com.example.carboncredit.model.Admin;
import com.example.carboncredit.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @PostMapping("/login")
    public ResponseEntity<ResponseObj> loginAdmin (@RequestBody AdminLoginRequestDTO adminLoginRequestDTO){
        try{
            Admin admin = adminService.loginAdmin(adminLoginRequestDTO);
            return new ResponseEntity<>(new ResponseObj(true,"Login Susseed",admin), HttpStatus.OK);
        }catch (Exception e){
            if(e instanceof UserNotFoundException){
                return new ResponseEntity<>(new ResponseObj(false,"Login Failed!",null),HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(new ResponseObj(false,"login Failed!",null),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
