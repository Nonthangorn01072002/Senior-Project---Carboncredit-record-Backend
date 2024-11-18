package com.example.carboncredit.service;

import com.example.carboncredit.dto.AddReplacementCertificateDTO;
import com.example.carboncredit.model.Company;
import com.example.carboncredit.model.Replacement;
import com.example.carboncredit.repository.CompanyRepository;
import com.example.carboncredit.repository.ReplacementRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ReplacementServiceImpl implements ReplacementService{

    @Autowired
    private ReplacementRepository replacementRepository;
    @Autowired
    private CompanyRepository companyRepository;

    @Override
    public Replacement findReplacementByReplacementId(Map<String,String> map) throws Exception {
        int replacementId = Integer.parseInt(map.get("replacementId"));

        Replacement replacement = replacementRepository.getReplacementByReplacementId(replacementId);
        if (replacement != null) {
            return replacement;
        } else {
            throw new EntityNotFoundException("Company not found with id: " + replacementId);
        }
    }

    @Override
    public Replacement addReplacementByOneMap(Company company, String createDate, String replacementName) throws Exception {
        try{
            Replacement replacement = new Replacement(replacementName,createDate,company);
            return replacementRepository.save(replacement);
        }catch(Exception e){
            e.printStackTrace();
            return null;
        }
    }


    @Override
    public Replacement addReplacementByCertificate(Company company, String createDate, String replacementName) {
        try{
            Replacement rp = new Replacement(replacementName,createDate,company);
            return replacementRepository.save(rp);
        }catch(Exception e){
            e.printStackTrace();
            return null;
        }

    }


}
