package com.example.carboncredit.service;

import com.example.carboncredit.dto.AddCompanyRequestDTO;
import com.example.carboncredit.dto.LoginRequestDTO;
import com.example.carboncredit.dto.SearchCompanyByUsernaneDTO;
import com.example.carboncredit.model.Company;


import java.util.List;
import java.util.Map;

public interface CompanyService {
    Company loginCompany (LoginRequestDTO loginRequestDTO) throws Exception;
    Company addCompany (AddCompanyRequestDTO addCompanyRequestDTO) throws Exception;
    List<Company> getNeedActiveCompany(Map<String,String>map) throws Exception;
    Company updateActiveStatus(Map<String, String> map);
    Company profileCompany(Map<String, String> map) throws Exception;
    int getCompanyByUsername(SearchCompanyByUsernaneDTO searchCompanyByUsernaneDTO)throws Exception;
    Company updateCompanyTotalCarbonCreditUse(Company company,Double useCarbonCredit) throws Exception;
    Company upodateCompanyAddTotalCarboncreditUse(Map<String,String>map) throws Exception;
    Company saveReduceEmission(Map<String,String>map) throws Exception;
    Company updateCompanyAddTotalCarboncreditUseForServiceCall(double carbonCredit,int companyId) throws Exception;
}
