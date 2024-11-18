package com.example.carboncredit.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UpdateStatusCompanyDTO {
    private String companyId;
    private String companyLocation;
    private Double totalCarbonCredit;
    private String companyOpenAccountDate;
    private String companyPhone;
    private String companyEmail;
    private String companyType;
    private String companyActiveStatus;
    private String username;
    private String password;
}
