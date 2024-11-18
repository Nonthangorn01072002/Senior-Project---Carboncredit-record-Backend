package com.example.carboncredit.service;

import com.example.carboncredit.exception.CompanyNotFoundExecption;
import com.example.carboncredit.exception.EmissionFactorNnotFoundException;
import com.example.carboncredit.model.Company;
import com.example.carboncredit.model.EmissionFactor;
import com.example.carboncredit.repository.EmissionFactorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class EmissionFactorServiceImpl implements EmissionFactorService{

    @Autowired
    private EmissionFactorRepository emissionFactorRepository;



    @Override
    public List<EmissionFactor> getEmissionFactorByType(Map<String, String> map) {
        String type = map.get("emissionFactTypeName");
        List<EmissionFactor> emissionFactorslist = emissionFactorRepository.getEmissionFactorByEmissionFactTypeName(type);
        if(emissionFactorslist == null){
            throw new EmissionFactorNnotFoundException();
        }
        return emissionFactorslist;
    }

    @Override
    public List<EmissionFactor> getAllEmissionFactor() {
        List<EmissionFactor> emissionFac = emissionFactorRepository.findAll();
        return emissionFac;
    }

}
