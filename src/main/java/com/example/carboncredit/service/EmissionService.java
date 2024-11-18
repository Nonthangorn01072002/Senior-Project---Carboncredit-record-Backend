package com.example.carboncredit.service;

import com.example.carboncredit.dto.*;
import com.example.carboncredit.model.Emission;

import java.util.List;
import java.util.Map;

public interface EmissionService {
    List<Emission> getEmissionByCompanyID(Map<String,String> map);
    List<Emission> addEmission(List<AddEmissionRequestDTO> addEmissionRequestDTO)throws Exception;
    List<EmissionResultDTO> summaryEmission(Map<String,String> map)throws Exception;
    List<Emission> findListEmissionByYearMonthCompanyId(Map<String,String> map)throws Exception;
    List<Emission> updateEmission(List<UpdateEmissionRequestDTO> updateEmissionRequestDTO)throws Exception;
    List<EmissionResultByMonthYearDTO> findListEmissionByYearMonth(Map<String,String> map)throws Exception;
    List<EmissionResultDTO> getEmissionResultByCompanyId(Map<String,String> map)throws Exception;
    List<EmissionResultByMonthYearDTO> getEmissionResultByYearMonth(Map<String,String> map)throws Exception;
    // add Emission ---> find Emission month -1 ---> summary to get CarbonCredit
    ReduceEmissionDTO getReduceByCurrentMonthCompareLastMonthEmission(Map<String,String> map)throws Exception;
    CompareToCalculateDTO calulateCompareEmission(List<Emission> emissionList)throws Exception;
    EmissionResultByMonthYearDTO calulateReduceEmissionByCompanyId(String month,String year,int companyId) throws Exception;
    Emission getFirstEmissionByCIDmonthYear(Map<String,String> map) throws Exception;
    List<Emission> updateReplacementForEmission(Map<String,String> map)throws Exception;
    List<EmissionResultDTO> summaryPerYear(Map<String,String> map)throws Exception;
}
