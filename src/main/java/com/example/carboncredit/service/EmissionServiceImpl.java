package com.example.carboncredit.service;

import com.example.carboncredit.dto.*;
import com.example.carboncredit.exception.EmissionNotFound;
import com.example.carboncredit.model.*;
import com.example.carboncredit.repository.*;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class EmissionServiceImpl implements EmissionService{

    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private  EmissionRepository emissionRepository;
    @Autowired
    private EmissionFactorRepository emissionFactorRepository;
    @Autowired
    private ReplacementRepository replacementRepository;
    @Autowired
    private CompanyServiceImpl companyServiceImpl;
    @Autowired
    private ReplacementBoughtCertificateRepository replacementBoughtCertificateRepository;
    @Autowired
    private ReplacementProjectRepository replacementProjectRepository;

    @Override
    public List<Emission> getEmissionByCompanyID(Map<String, String> map) {
        int cid = Integer.parseInt(map.get("companyId"));
//        Company company = companyRepository.getCompanyByCompanyIdEquals(cid);
        List<Emission> emissionList = emissionRepository.getEmissionByCompany_CompanyId(cid);
        if(emissionList.isEmpty()){
            throw new EmissionNotFound();
        }
        return emissionList;
    }


    @Override
    @Transactional
    public List<Emission> addEmission(List<AddEmissionRequestDTO> addEmissionRequestDTO) throws Exception {
        List<Emission> emissionList = new ArrayList<>();

        for (AddEmissionRequestDTO dto : addEmissionRequestDTO) {
            double ucps = dto.getUsedCarbonfootprintScore();
            String fdate = dto.getEmissionCreateDate();
            String month = dto.getMonth();
            String year = dto.getYear();
            double tccu = dto.getTotalCarbonCreditUse();
            Company company = companyRepository.getCompanyByCompanyId(dto.getCompanyId());
            EmissionFactor emissionFactor = emissionFactorRepository.getEmissionFactorByEmissionFactIdEquals(dto.getEmissionFactId());
            Replacement replacement = replacementRepository.getReplacementByReplacementId(dto.getReplacementId());

            Emission emission = new Emission(
                    ucps,
                    fdate,
                    month,
                    year,
                    tccu,
                    company,
                    emissionFactor,
                    replacement
            );
            emissionList.add(emission);
        }
        return emissionRepository.saveAll(emissionList);
    }

    @Override
    public List<EmissionResultDTO> summaryEmission(Map<String, String> map) throws Exception {
        int companyId = Integer.parseInt(map.get("companyId"));
        List<EmissionResultDTO> emissiondto = null;
        if (emissiondto != null) {
            return emissiondto;
        } else {
            throw new EntityNotFoundException("Company not found with id: " + companyId);
        }
    }

    @Override
    public List<Emission> findListEmissionByYearMonthCompanyId(Map<String, String> map) throws Exception {
        int companyId = Integer.parseInt(map.get("companyId"));
        String year = map.get("year");
        String month = map.get("month");
        List<Emission> emissionList = (List<Emission>) emissionRepository.getEmissionByMonthAndYearAndCompany_CompanyId(month, year, companyId);
        if (emissionList != null) {
            return emissionList;
        } else {
            throw new EntityNotFoundException("Company not found with id: " + companyId);
        }
    }

    @Override
    public List<Emission> updateEmission(List<UpdateEmissionRequestDTO> updateEmissionRequestDTO) throws Exception {
        List<Emission> emissionList = new ArrayList<>();

        for (UpdateEmissionRequestDTO dto : updateEmissionRequestDTO) {
            int eid = dto.getEmissionId();
            double ucps = dto.getUsedCarbonfootprintScore();
            String fdate = dto.getEmissionCreateDate();
            String month = dto.getMonth();
            String year = dto.getYear();
            double tccu = dto.getTotalCarbonCreditUse();
            Company company = companyRepository.getCompanyByCompanyIdEquals(dto.getCompanyId());
            EmissionFactor emissionFactor = emissionFactorRepository.getEmissionFactorByEmissionFactIdEquals(dto.getEmissionFactId());
            Replacement replacement = replacementRepository.getReplacementByReplacementId(dto.getReplacementId());
            List<Emission> existingEmissions = emissionRepository.findByEmissionIdAndCompanyAndEmissionFactorAndMonthAndYear(
                    eid,company, emissionFactor, month, year);

            Emission emission;
            if (!existingEmissions.isEmpty()) {
                emission = existingEmissions.get(0);
                emission.setUsedCarbonfootprintScore(ucps);
                emission.setMonth(month);
                emission.setYear(year);
                emission.setTotalCarbonCreditUse(tccu);
                emission.setReplacement(replacement);
            } else {
                emission = new Emission(
                        eid,
                        ucps,
                        fdate,
                        month,
                        year,
                        tccu,
                        company,
                        emissionFactor,
                        replacement
                );
            }
            emissionList.add(emission);
        }

        return emissionRepository.saveAll(emissionList);

    }

    @Override
    public List<EmissionResultByMonthYearDTO> findListEmissionByYearMonth(Map<String, String> map) throws Exception {
        int year = Integer.parseInt(map.get("year"));
        int month = Integer.parseInt(map.get("month"));
        List<EmissionResultByMonthYearDTO> emissionList = null;
        if (emissionList != null) {
            return emissionList;
        } else {
            throw new EntityNotFoundException("Emission not found with Year : " + year + " and Month : " + month);
        }
    }

    @Override
    public List<EmissionResultDTO> getEmissionResultByCompanyId(Map<String, String> map) throws Exception {
        Integer companyId = Integer.parseInt(map.get("companyId"));
        List<Emission> emissionlist = emissionRepository.getEmissionByCompany_CompanyId(companyId);
        List<EmissionResultDTO> emissiondtos = new ArrayList<>();
        Map<String, String> monthAndYear = new HashMap<>();
        Double eResult = 0.0;
        Double eResultWithOutCarbonCredit = 0.0;

        for (Emission emission : emissionlist) {
            String year = monthAndYear.get(emission.getMonth());
            if (year == null || !year.equals(emission.getYear())) {
                monthAndYear.put(emission.getMonth(), emission.getYear());
            }
        }

        for (Map.Entry<String, String> entry : monthAndYear.entrySet()) {
            List<Emission> resultEachMonth = emissionlist.stream()
                    .filter(i -> i.getMonth().equals(entry.getKey()) && i.getYear().equals(entry.getValue()))
                    .collect(Collectors.toList());

            Replacement replacement = resultEachMonth.get(0).getReplacement();
            eResult = 0.0;
            for (Emission emission : resultEachMonth) {
                eResult += emission.getUsedCarbonfootprintScore() * emission.getEmissionFactor().getFactorValue();
                eResultWithOutCarbonCredit += emission.getUsedCarbonfootprintScore() * emission.getEmissionFactor().getFactorValue();
            }

            double total = eResult - resultEachMonth.get(0).getTotalCarbonCreditUse();

            emissiondtos.add(new EmissionResultDTO(
                    total,
                    entry.getKey(),
                    entry.getValue(),
                    resultEachMonth.get(0).getTotalCarbonCreditUse(),
                    eResultWithOutCarbonCredit,
                    replacement)
            );
        }

        return emissiondtos;
    }

    @Override
    public List<EmissionResultByMonthYearDTO> getEmissionResultByYearMonth(Map<String, String> map) throws Exception {
        
        String MapMonth = map.get("month");
        String MapYear = map.get("year");

        List<Emission> emissionList = emissionRepository.findByMonthAndYear(MapMonth, MapYear);
        List<EmissionResultByMonthYearDTO> eDTO = new ArrayList<>();
        Map<String, String> monthAndYear = new HashMap<>();
        Double eResult = 0.0;

        for (Emission emission : emissionList) {
            String year = monthAndYear.get(emission.getMonth());
            if (year == null || !year.equals(emission.getYear())) {
                monthAndYear.put(emission.getMonth(), emission.getYear());
            }
        }

        for (Map.Entry<String, String> entry : monthAndYear.entrySet()) {
            List<Emission> resultEachMonth = emissionList.stream()
                    .filter(i -> i.getMonth().equals(entry.getKey()) && i.getYear().equals(entry.getValue()))
                    .collect(Collectors.toList());

            Map<Integer, List<Emission>> emissionsByCompany = resultEachMonth.stream()
                    .collect(Collectors.groupingBy(emission -> emission.getCompany().getCompanyId()));

            for (Map.Entry<Integer, List<Emission>> companyEntry : emissionsByCompany.entrySet()) {
                List<Emission> emissionsForCompany = companyEntry.getValue();
                Company company = emissionsForCompany.get(0).getCompany();

                eResult = 0.0;
                for (Emission emission : emissionsForCompany) {
                    eResult += emission.getUsedCarbonfootprintScore() * emission.getEmissionFactor().getFactorValue();
                }

                double total = eResult - emissionsForCompany.get(0).getTotalCarbonCreditUse();
                eDTO.add(new EmissionResultByMonthYearDTO(total, entry.getKey(), entry.getValue(), company));
            }
        }
        return eDTO;
    }

    @Override
    public ReduceEmissionDTO getReduceByCurrentMonthCompareLastMonthEmission(Map<String, String> map) throws Exception {
        return null;
    }

    @Override
    public CompareToCalculateDTO calulateCompareEmission(List<Emission> emissionList) throws Exception {
        try{

            Map<String, String> monthAndYear = new HashMap<>();
            Double eResult = 0.0;

            for (Emission emission : emissionList) {
                String year = monthAndYear.get(emission.getMonth());
                if (year == null || !year.equals(emission.getYear())) {
                    monthAndYear.put(emission.getMonth(), emission.getYear());
                }
            }

            for (Map.Entry<String, String> entry : monthAndYear.entrySet()) {
                List<Emission> resultEachMonth = emissionList.stream()
                        .filter(i -> i.getMonth().equals(entry.getKey()) && i.getYear().equals(entry.getValue()))
                        .collect(Collectors.toList());

                Map<Integer, List<Emission>> emissionsByCompany = resultEachMonth.stream()
                        .collect(Collectors.groupingBy(emission -> emission.getCompany().getCompanyId()));

                for (Map.Entry<Integer, List<Emission>> companyEntry : emissionsByCompany.entrySet()) {
                    List<Emission> emissionsForCompany = companyEntry.getValue();
                    Company company = emissionsForCompany.get(0).getCompany();

                    eResult = 0.0;
                    for (Emission emission : emissionsForCompany) {
                        eResult += emission.getUsedCarbonfootprintScore() * emission.getEmissionFactor().getFactorValue();
                    }

                    double total = eResult - emissionsForCompany.get(0).getTotalCarbonCreditUse();
                    CompareToCalculateDTO ctDTO = new CompareToCalculateDTO(total,"1","7");
                    return ctDTO;
                }
            }
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
        return null;
    }

    @Override
    public EmissionResultByMonthYearDTO calulateReduceEmissionByCompanyId(String getMonth, String getYear, int companyId) throws Exception {
        try{

            List<Emission> emissionList = emissionRepository.getEmissionByMonthAndYearAndCompany_CompanyId(getMonth, getYear, companyId);
            Map<String, String> monthAndYear = new HashMap<>();
            Double eResult = 0.0;

            // สร้างแผนที่ monthAndYear ที่มีการแมปเดือนกับปี
            for (Emission emission : emissionList) {
                String year = monthAndYear.get(emission.getMonth());
                if (year == null || !year.equals(emission.getYear())) {
                    monthAndYear.put(emission.getMonth(), emission.getYear());
                }
            }

            Company company = null;
            Double totalResult = 0.0;

            for (Map.Entry<String, String> entry : monthAndYear.entrySet()) {
                List<Emission> resultEachMonth = emissionList.stream()
                        .filter(i -> i.getMonth().equals(entry.getKey()) && i.getYear().equals(entry.getValue()))
                        .collect(Collectors.toList());

                Map<Integer, List<Emission>> emissionsByCompany = resultEachMonth.stream()
                        .collect(Collectors.groupingBy(emission -> emission.getCompany().getCompanyId()));

                for (Map.Entry<Integer, List<Emission>> companyEntry : emissionsByCompany.entrySet()) {
                    List<Emission> emissionsForCompany = companyEntry.getValue();
                    company = emissionsForCompany.get(0).getCompany();

                    eResult = 0.0;
                    for (Emission emission : emissionsForCompany) {
                        eResult += emission.getUsedCarbonfootprintScore() * emission.getEmissionFactor().getFactorValue();
                    }

                    double total = eResult - emissionsForCompany.get(0).getTotalCarbonCreditUse();
                    totalResult += total;
                }
            }

            return new EmissionResultByMonthYearDTO(totalResult, getMonth, getYear, company);

        } catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Emission getFirstEmissionByCIDmonthYear(Map<String,String> map) throws Exception {
        try{
            int cid = Integer.parseInt(map.get("companyId"));
            String year = map.get("year");
            String month = map.get("month");

            List<Emission> emissionList = emissionRepository.getEmissionByMonthAndYearAndCompany_CompanyId(month, year, cid);
            Emission emission = emissionList.get(0);
            return emission;
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public List<Emission> updateReplacementForEmission(Map<String, String> map) throws Exception {
        try {
            int companyId = Integer.parseInt(map.get("companyId"));
            String year = map.get("year");
            String month = map.get("month");
            Double totalCarbonCreditUse = Double.parseDouble(map.get("totalCarbonCreditUse"));
            int replacementId = Integer.parseInt(map.get("replacementId"));
            String replacementType = map.get("replacementType");

            Company company = companyRepository.getCompanyByCompanyId(companyId);
            List<Emission> listEmission = emissionRepository.getEmissionByCompanyCompanyIdAndYearAndMonth(company.getCompanyId(), year, month);
            Replacement rpCarbonCredit = replacementRepository.getReplacementByReplacementId(0);

            if("CarbonCredit".equals(replacementType)){
                companyServiceImpl.updateCompanyTotalCarbonCreditUse(company, totalCarbonCreditUse);

                for (Emission emission : listEmission) {
                    emission.setTotalCarbonCreditUse(totalCarbonCreditUse);
                    emission.setReplacement(rpCarbonCredit);
                }
            }

            if("Certificate".equals(replacementType)){
                ReplacementBoughtCertificate rpBC = replacementBoughtCertificateRepository.getReplacementBoughtCertificateBycertificateId(replacementId);
                Replacement replacement = replacementRepository.getReplacementByReplacementId(rpBC.getReplacement().getReplacementId());

                for (Emission emission : listEmission) {
                    emission.setTotalCarbonCreditUse(totalCarbonCreditUse);
                    emission.setReplacement(replacement);
                }
            }

            if("Project".equals(replacementType)){
                ReplacementProject rpP = replacementProjectRepository.getReplacementProjectByProjectProjectId(replacementId);
                Replacement replacement = replacementRepository.getReplacementByReplacementId(rpP.getReplacement().getReplacementId());

                for (Emission emission : listEmission) {
                    emission.setTotalCarbonCreditUse(totalCarbonCreditUse);
                    emission.setReplacement(replacement);
                }
            }

            return emissionRepository.saveAll(listEmission);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public List<EmissionResultDTO> summaryPerYear(Map<String, String> map) throws Exception {
        Integer companyId = Integer.parseInt(map.get("companyId"));
        String mapYear = map.get("year");
        List<Emission> emissionlist = emissionRepository.getEmissionByCompanyCompanyIdAndYear(companyId,mapYear);
        List<EmissionResultDTO> emissiondtos = new ArrayList<>();
        Map<String, String> monthAndYear = new HashMap<>();
        Double eResult = 0.0;
        Double eResultWithOutCarbonCredit = 0.0;

        for (Emission emission : emissionlist) {
            String year = monthAndYear.get(emission.getMonth());
            if (year == null || !year.equals(emission.getYear())) {
                monthAndYear.put(emission.getMonth(), emission.getYear());
            }
        }

        for (Map.Entry<String, String> entry : monthAndYear.entrySet()) {
            List<Emission> resultEachMonth = emissionlist.stream()
                    .filter(i -> i.getMonth().equals(entry.getKey()) && i.getYear().equals(entry.getValue()))
                    .collect(Collectors.toList());

            Replacement replacement = resultEachMonth.get(0).getReplacement();
            eResult = 0.0;
            for (Emission emission : resultEachMonth) {
                eResult += emission.getUsedCarbonfootprintScore() * emission.getEmissionFactor().getFactorValue();
                eResultWithOutCarbonCredit += emission.getUsedCarbonfootprintScore() * emission.getEmissionFactor().getFactorValue();
            }

            double total = eResult - resultEachMonth.get(0).getTotalCarbonCreditUse();
            emissiondtos.add(new EmissionResultDTO(total, entry.getKey(), entry.getValue(),resultEachMonth.get(0).getTotalCarbonCreditUse(),eResultWithOutCarbonCredit,replacement));
        }

        return emissiondtos;
    }

}
