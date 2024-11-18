package com.example.carboncredit.service;

import com.example.carboncredit.dto.AddCompanyRequestDTO;
import com.example.carboncredit.dto.LoginRequestDTO;

import com.example.carboncredit.dto.SearchCompanyByUsernaneDTO;
import com.example.carboncredit.exception.CompanyNameExistException;
import com.example.carboncredit.exception.CompanyNotFoundExecption;
import com.example.carboncredit.exception.UserNotFoundException;
import com.example.carboncredit.model.Company;

import com.example.carboncredit.repository.CompanyRepository;


import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class CompanyServiceImpl implements CompanyService {

    @Autowired
    private CompanyRepository companyRepository;




    @Override
    public Company loginCompany(LoginRequestDTO loginRequestDTO) throws Exception {

        String username = loginRequestDTO.getUsername();
        String password = loginRequestDTO.getPassword();

        Company company = companyRepository.getCompanyByUsernameEquals(username);
        if (company == null || !company.getPassword().equals(password)) {
            throw new UserNotFoundException();
        }

        return company;

    }

    @Override
    public Company addCompany(AddCompanyRequestDTO addCompanyRequestDTO) throws Exception {

        Company existCompany = companyRepository.getCompanyByCompanyNameEquals(addCompanyRequestDTO.getCompanyName());
        if (existCompany != null) {
            throw new CompanyNameExistException();
        }
        Company company = new Company(addCompanyRequestDTO);
        return companyRepository.save(company);

    }

    @Override
    public List<Company> getNeedActiveCompany(Map<String,String>map) throws Exception {
        String status = map.get("status");
        List<Company> companys = companyRepository.getCompanyByCompanyActiveStatusEquals(status);
        if(companys == null){
            throw new CompanyNotFoundExecption();
        }
        return companys;
    }

    @Override
    public Company updateActiveStatus(Map<String, String> map) {

        int companyId = Integer.parseInt(map.get("companyId"));
        Company company = companyRepository.getCompanyByCompanyIdEquals(companyId);

        if (company != null) {
            String companyActiveStatus = map.get("companyActiveStatus");
            company.setCompanyActiveStatus(companyActiveStatus);
            return companyRepository.save(company);
        } else {
            throw new EntityNotFoundException("Company not found with id: " + companyId);
        }
    }

    @Override
    public Company profileCompany(Map<String, String> map) throws Exception {

        int companyId = Integer.parseInt(map.get("companyId"));
        Company company = companyRepository.getCompanyByCompanyIdEquals(companyId);
        if (company != null) {
            return company;
        } else {
            throw new EntityNotFoundException("Company not found with id: " + companyId);
        }
    }

    @Override
    public int getCompanyByUsername(SearchCompanyByUsernaneDTO searchCompanyByUsernaneDTO) throws Exception {
        String username = searchCompanyByUsernaneDTO.getUsername();
        Company company = companyRepository.getCompanyByUsernameEquals(username);
        if (company != null) {
            int id = company.getCompanyId();
            return id;
        } else {
            throw new EntityNotFoundException("Company not found with Username: " + username);
        }
    }

    @Override
    public Company updateCompanyTotalCarbonCreditUse(Company company, Double useCarbonCredit) throws Exception {

        Double remaining = company.getTotalCarbonCredit() - useCarbonCredit;
        company.setTotalCarbonCredit(remaining);

        return companyRepository.save(company);
    }

    @Override
    public Company upodateCompanyAddTotalCarboncreditUse(Map<String, String> map) throws Exception {
        Double carboncredit = Double.parseDouble(map.get("carbonCredit"));
        Integer companyId = Integer.parseInt(map.get("companyId"));
        Double total =0.0;
        Company company = companyRepository.getCompanyByCompanyId(companyId);
        total = company.getTotalCarbonCredit() + carboncredit;
        company.setTotalCarbonCredit(total);
        return companyRepository.save(company);
    }



    @Override
    public Company saveReduceEmission(Map<String, String> map) throws Exception {
        try {
            int companyId = Integer.parseInt(map.get("companyId"));
            String currentMonth = map.get("month");
            String currentYear = map.get("year");
            double reduce = Double.parseDouble(map.get("reduce"));
            String lastMonth = map.get("lastMonth");
            String lastYear = map.get("lastYear");

            Company company = companyRepository.getCompanyByCompanyId(companyId);

            double total = company.getTotalCarbonCredit() + reduce;
//            replacementCarbonCreditService.addReplacementCarbonCredit(company,currentYear, currentMonth, lastYear, lastMonth, reduce);
            company.setTotalCarbonCredit(total);

            return companyRepository.save(company);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Company updateCompanyAddTotalCarboncreditUseForServiceCall(double carbonCredit, int companyId) throws Exception {
        Double total =0.0;
        Company company = companyRepository.getCompanyByCompanyId(companyId);
        total = company.getTotalCarbonCredit() + carbonCredit;
        company.setTotalCarbonCredit(total);
        return companyRepository.save(company);
    }


}
