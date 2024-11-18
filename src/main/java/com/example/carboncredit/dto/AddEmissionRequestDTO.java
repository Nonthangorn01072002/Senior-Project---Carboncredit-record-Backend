package com.example.carboncredit.dto;

import com.example.carboncredit.model.Company;
import com.example.carboncredit.model.EmissionFactor;
import com.example.carboncredit.model.Replacement;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AddEmissionRequestDTO {
    private Double usedCarbonfootprintScore;
    private String emissionCreateDate;
    private String month;
    private String year;
    private Double totalCarbonCreditUse;
    private int replacementId;
    private int companyId;
    private int emissionFactId;
}
