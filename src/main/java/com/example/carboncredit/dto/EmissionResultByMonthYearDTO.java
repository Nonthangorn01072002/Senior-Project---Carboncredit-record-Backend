package com.example.carboncredit.dto;

import com.example.carboncredit.model.Company;
import com.example.carboncredit.model.Replacement;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmissionResultByMonthYearDTO {
    Double total;
    String month;
    String year;
    private Company company;


}
