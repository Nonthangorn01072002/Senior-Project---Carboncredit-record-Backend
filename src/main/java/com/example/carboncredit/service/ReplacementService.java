package com.example.carboncredit.service;

import com.example.carboncredit.dto.AddReplacementCertificateDTO;
import com.example.carboncredit.model.Company;
import com.example.carboncredit.model.Replacement;

import java.util.Map;

public interface ReplacementService {
    Replacement findReplacementByReplacementId(Map<String,String> map)throws Exception;
    Replacement addReplacementByOneMap(Company company, String createDate, String replacementName)throws Exception;
    Replacement addReplacementByCertificate(Company company, String createDate, String replacementName) ;
}
