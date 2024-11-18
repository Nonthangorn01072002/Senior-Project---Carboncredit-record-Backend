package com.example.carboncredit.model;

import com.example.carboncredit.dto.AddCompanyRequestDTO;
import com.example.carboncredit.dto.UpdateStatusCompanyDTO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Entity
@Table(name="company")
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int companyId;

    @Column(length = 200)
    private String companyName;

    @Column(length = 255)
    private String companyLocation;

    private Double totalCarbonCredit;

    private String companyOpenAccountDate;

    @Column(length = 10)
    private String companyPhone;

    @Column(length = 100)
    private String companyEmail;

    @Column(length = 20)
    private String companyType;

    @Column(length = 10)
    private String companyActiveStatus;

    @Column(length = 255)
    private String username;
    @Column(length = 255)
    private String password;

    public Company(AddCompanyRequestDTO addCompanyRequestDTO) {
        this.companyName = addCompanyRequestDTO.getCompanyName();
        this.companyLocation = addCompanyRequestDTO.getCompanyLocation();
        this.totalCarbonCredit = addCompanyRequestDTO.getTotalCarbonCredit();
        this.companyOpenAccountDate = addCompanyRequestDTO.getCompanyOpenAccountDate();
        this.companyPhone = addCompanyRequestDTO.getCompanyPhone();
        this.companyEmail = addCompanyRequestDTO.getCompanyEmail();
        this.companyType = addCompanyRequestDTO.getCompanyType();
        this.companyActiveStatus = addCompanyRequestDTO.getCompanyActiveStatus();
        this.username = addCompanyRequestDTO.getUsername();
        this.password = addCompanyRequestDTO.getPassword();
    }

    public Company(String companyName, String companyLocation, Double totalCarbonCredit, String companyOpenAccountDate, String companyPhone, String companyEmail, String companyType, String companyActiveStatus, String username, String password) {
        this.companyName = companyName;
        this.companyLocation = companyLocation;
        this.totalCarbonCredit = totalCarbonCredit;
        this.companyOpenAccountDate = companyOpenAccountDate;
        this.companyPhone = companyPhone;
        this.companyEmail = companyEmail;
        this.companyType = companyType;
        this.companyActiveStatus = companyActiveStatus;
        this.username = username;
        this.password = password;
    }

}
