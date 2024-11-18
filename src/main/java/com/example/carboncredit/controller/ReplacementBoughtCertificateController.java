package com.example.carboncredit.controller;

import com.example.carboncredit.dto.AddCompanyRequestDTO;
import com.example.carboncredit.dto.AddReplacementCertificateDTO;
import com.example.carboncredit.dto.RemainingCertificateDTO;
import com.example.carboncredit.dto.ResponseObj;
import com.example.carboncredit.exception.CompanyNameExistException;
import com.example.carboncredit.model.Company;
import com.example.carboncredit.model.ReplacementBoughtCertificate;
import com.example.carboncredit.service.ReplacementBoughtCertificateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/replacementBoughtCertificate")
@Configuration
@EnableWebMvc
public class ReplacementBoughtCertificateController {

    @Autowired
    ReplacementBoughtCertificateService replacementBoughtCertificateService;

    @PostMapping("/addReplacementCertificate")
    public ResponseEntity<ResponseObj> addReplacementCertificate (@RequestBody AddReplacementCertificateDTO addReplacementCertificateDTO){
        try {
            ReplacementBoughtCertificate rpBC = replacementBoughtCertificateService.addReplacementCertificate(addReplacementCertificateDTO);
            return new ResponseEntity<>(new ResponseObj(true, "Add company successfully!", rpBC), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ResponseObj(false, "Add company failed!", null), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/findReBCbyCompanyId")
    public ResponseEntity<ResponseObj> findReBCbyCompanyId(@RequestBody Map<String , String> map){
        try{
            List<ReplacementBoughtCertificate> rpBC = replacementBoughtCertificateService.findReplacementByCid(map);
            return new ResponseEntity<>(new ResponseObj(true,"Oh here your certificate :D",rpBC),HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(new ResponseObj(false,"Cant find your Bought Certificate :[",null),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/remainCertificate")
    public ResponseEntity<ResponseObj> remainCertificate(@RequestBody Map<String , String> map){
        try{
            RemainingCertificateDTO remainingCertificateDTO = replacementBoughtCertificateService.remaingCertificateByCetificateId(map);
            return new ResponseEntity<>(new ResponseObj(true,"Oh here your certificate :D",remainingCertificateDTO),HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(new ResponseObj(false,"Cant find your Bought Certificate :[",null),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
