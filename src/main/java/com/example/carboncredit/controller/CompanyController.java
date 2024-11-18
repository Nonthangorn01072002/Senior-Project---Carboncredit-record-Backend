package com.example.carboncredit.controller;


import com.example.carboncredit.dto.*;
import com.example.carboncredit.exception.CompanyNameExistException;
import com.example.carboncredit.exception.UserNotFoundException;
import com.example.carboncredit.model.Company;
import com.example.carboncredit.service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/companies")
public class CompanyController {

    @Autowired
    private CompanyService companyService;

    @PostMapping("/login")
    public ResponseEntity<ResponseObj> loginCompany (@RequestBody LoginRequestDTO loginRequestDTO){
        try {
            Company company = companyService.loginCompany(loginRequestDTO);
            return new ResponseEntity<>(new ResponseObj(true, "Login successfully!", company), HttpStatus.OK);
        }
        catch (Exception e) {
            if (e instanceof UserNotFoundException) {
                return new ResponseEntity<>(new ResponseObj(false, "Login failed!", null), HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(new ResponseObj(false, "Login failed!", null), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/addcompany")
    public ResponseEntity<ResponseObj> addCompany (@RequestBody AddCompanyRequestDTO addCompanyRequestDTO){
        try {
            Company company = companyService.addCompany(addCompanyRequestDTO);
            return new ResponseEntity<>(new ResponseObj(true, "Add company successfully!", company), HttpStatus.OK);
        } catch (Exception e) {
            if (e instanceof CompanyNameExistException) {
                return new ResponseEntity<>(new ResponseObj(false, "Company name exist in database!", null), HttpStatus.CONFLICT);
            }
            return new ResponseEntity<>(new ResponseObj(false, "Add company failed!", null), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/listNeedActiveCompany")
    public ResponseEntity<ResponseObj> getListCompany(@RequestBody Map<String,String> map){
        try{
            List<Company> companys = companyService.getNeedActiveCompany(map);
            return new ResponseEntity<>(new ResponseObj(true,"Get list company complete :) ",companys),HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(new ResponseObj(false,"Get list company fail :< ",null),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/updateStatusCompany")
    public ResponseEntity<ResponseObj> updateCompany(@RequestBody Map<String,String> map){
        try {
            Company company = companyService.updateActiveStatus(map);
            return new ResponseEntity<>(new ResponseObj(true, "Add company successfully!", company), HttpStatus.OK);
        } catch (Exception e) {
            if (e instanceof CompanyNameExistException) {
                return new ResponseEntity<>(new ResponseObj(false, "Company name exist in database!", null), HttpStatus.CONFLICT);
            }
            return new ResponseEntity<>(new ResponseObj(false, "Add company failed!", null), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/profileCompanyById")
    public ResponseEntity<ResponseObj> getProfileCompanyById(@RequestBody Map<String,String> map){
        try {
            Company company = companyService.profileCompany(map);
            return new ResponseEntity<>(new ResponseObj(true, "Get company successfully!", company), HttpStatus.OK);
        } catch (Exception e) {
            if (e instanceof CompanyNameExistException) {
                return new ResponseEntity<>(new ResponseObj(false, "Company name exist in database!", null), HttpStatus.CONFLICT);
            }
            return new ResponseEntity<>(new ResponseObj(false, "Add company failed!", null), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PostMapping("/getCompanyIdByUsername")
    public ResponseEntity<ResponseObj> getIdByCompanyUsername(@RequestBody SearchCompanyByUsernaneDTO searchCompanyByUsernaneDTO){
        try{
            int companyId = companyService.getCompanyByUsername(searchCompanyByUsernaneDTO);
            return new ResponseEntity<>(new ResponseObj(true, "Get company successfully!", companyId), HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(new ResponseObj(true, "Username not found", null), HttpStatus.OK);
        }
    }

    @PostMapping("/upodateCompanyAddTotalCarboncreditUse")
    public ResponseEntity<ResponseObj> upodateCompanyAddTotalCarboncreditUse(@RequestBody Map<String,String> map){
        try{
            Company company = companyService.upodateCompanyAddTotalCarboncreditUse(map);
            return new ResponseEntity<>(new ResponseObj(true, "Get company successfully!", company), HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(new ResponseObj(true, "Username not found", null), HttpStatus.OK);
        }
    }

    @PostMapping("/saveReduceEmission")
    public ResponseEntity<ResponseObj> saveReduceEmission(@RequestBody Map<String,String> map){
        try{
            Company company = companyService.saveReduceEmission(map);
            return new ResponseEntity<>(new ResponseObj(true, "Get company successfully!", company), HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(new ResponseObj(true, "Username not found", null), HttpStatus.OK);
        }
    }
}
