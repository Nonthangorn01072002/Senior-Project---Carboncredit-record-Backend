package com.example.carboncredit.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CompareToCalculateDTO {
    double sore;
    String month;
    String year;

    public CompareToCalculateDTO(double sore, String month, String year) {
        this.sore = sore;
        this.month = month;
        this.year = year;
    }
}
