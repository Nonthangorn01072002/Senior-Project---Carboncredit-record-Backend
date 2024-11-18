package com.example.carboncredit.repository;

import com.example.carboncredit.dto.EmissionResultByMonthYearDTO;
import com.example.carboncredit.dto.EmissionResultDTO;
import com.example.carboncredit.model.Admin;
import com.example.carboncredit.model.Company;
import com.example.carboncredit.model.Emission;
import com.example.carboncredit.model.EmissionFactor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EmissionRepository extends JpaRepository<Emission, Integer> {

    List<Emission> getEmissionByCompany_CompanyId(int company);

    List<Emission> findByMonthAndYear(String month, String year);

    List<Emission> getEmissionByMonthAndYearAndCompany_CompanyId(String month, String year, int companyId);


    List<Emission> findByEmissionIdAndCompanyAndEmissionFactorAndMonthAndYear(int emissionId,Company company, EmissionFactor emissionFactor, String month,String year);
    List<Emission> getEmissionByReplacementReplacementId(int replacementReplacementId);
    List<Emission> getEmissionByCompanyCompanyIdAndYearAndMonth(int companyId, String year, String month);
    List<Emission> getEmissionByCompanyCompanyIdAndYear(int companyId, String year);

}
