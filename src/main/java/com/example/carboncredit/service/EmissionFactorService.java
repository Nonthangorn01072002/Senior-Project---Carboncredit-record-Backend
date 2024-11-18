package com.example.carboncredit.service;

import com.example.carboncredit.model.EmissionFactor;

import java.util.List;
import java.util.Map;

public interface EmissionFactorService {
    List<EmissionFactor> getEmissionFactorByType(Map<String, String> map);
    List<EmissionFactor> getAllEmissionFactor();

}
