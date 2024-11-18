package com.example.carboncredit.service;

import com.example.carboncredit.dto.AddReplacementCertificateDTO;
import com.example.carboncredit.dto.RemainingCertificateDTO;
import com.example.carboncredit.model.ReplacementBoughtCertificate;

import java.util.List;
import java.util.Map;

public interface ReplacementBoughtCertificateService {
    ReplacementBoughtCertificate addReplacementCertificate(AddReplacementCertificateDTO addReplacementCertificateDTO) throws Exception;
    List<ReplacementBoughtCertificate> findReplacementByCid(Map<String,String>map) throws Exception;
    RemainingCertificateDTO remaingCertificateByCetificateId(Map<String,String>map) throws Exception;
}
