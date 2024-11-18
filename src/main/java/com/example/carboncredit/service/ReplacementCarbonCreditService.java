package com.example.carboncredit.service;

import com.example.carboncredit.dto.ReduceEmissionDTO;
import com.example.carboncredit.model.Company;
import com.example.carboncredit.model.ReplacementCarbonCredit;

import java.util.Map;

public interface ReplacementCarbonCreditService {
    ReplacementCarbonCredit addReplacementCarbonCredit(Map<String,String>map) throws Exception;
    ReduceEmissionDTO showReduceEmissionDTO(Map<String, String>map) throws Exception;

}
