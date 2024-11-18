package com.example.carboncredit.repository;

import com.example.carboncredit.model.Admin;
import com.example.carboncredit.model.EmissionFactor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Map;

public interface EmissionFactorRepository extends JpaRepository<EmissionFactor, Integer> {
    List<EmissionFactor> getEmissionFactorByEmissionFactTypeName(String type);
    EmissionFactor getEmissionFactorByEmissionFactIdEquals(int emisFactID);
}
