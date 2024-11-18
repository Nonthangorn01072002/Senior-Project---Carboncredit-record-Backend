package com.example.carboncredit.dto;

import com.example.carboncredit.model.Replacement;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class EmissionResultDTO {
    private Double total;
    private String month;
    private String year;
    private Double totalCarbonCreditUse;
    private Double totalWithOutCarbonCredit;
    private Replacement replacement;
}



