package com.example.carboncredit.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UpdateEmissionRequestDTO {

    private int emissionId;
    private Double usedCarbonfootprintScore;
    private String emissionCreateDate;
    private String month;
    private String year;
    private Double totalCarbonCreditUse;
    private int replacementId;
    private int companyId;
    private int emissionFactId;
}
