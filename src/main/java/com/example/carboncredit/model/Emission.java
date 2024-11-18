package com.example.carboncredit.model;

import com.example.carboncredit.dto.AddEmissionRequestDTO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Entity
@Table(name = "emission")
public class Emission {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int emissionId;
    private Double usedCarbonfootprintScore;
    private String emissionCreateDate;
    private String month;
    private String year;
    @Column(length = 20)
    private double totalCarbonCreditUse;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "companyId")
    private Company company;

    @ManyToOne
    @JoinColumn(name = "emissionFactId")
    private EmissionFactor emissionFactor;

    @ManyToOne
    @JoinColumn(name = "replacementId")
    private Replacement replacement;

    public Emission(double usedCarbonfootprintScore, String emissionCreateDate, String month, String year, double totalCarbonCreditUse, Company company, EmissionFactor emissionFactor, Replacement replacement) {
        this.usedCarbonfootprintScore = usedCarbonfootprintScore;
        this.emissionCreateDate = emissionCreateDate;
        this.month = month;
        this.year = year;
        this.totalCarbonCreditUse = totalCarbonCreditUse;
        this.company = company;
        this.emissionFactor = emissionFactor;
        this.replacement = replacement;
    }
}
