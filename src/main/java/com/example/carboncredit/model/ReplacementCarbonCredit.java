package com.example.carboncredit.model;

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
@Table(name = "replacementCarbonCredit")
public class ReplacementCarbonCredit {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int replacementCarbonCreditId;
    private String rCCStartYear;
    private String rCCStartMonth;
    private String rccEndYear;
    private String rCCEndMonth;
    private double rCCTotal;
    private String rCCCanUseOnDate;
    @Column(length = 20)
    private String rCCType;

    @ManyToOne
    @JoinColumn(name = "replacementId")
    private Replacement replacement;

    public ReplacementCarbonCredit(String rCCStartYear, String rCCStartMonth, String rccEndYear, String rCCEndMonth, double rCCTotal, String rCCCanUseOnDate, String rCCType, Replacement replacement) {
        this.rCCStartYear = rCCStartYear;
        this.rCCStartMonth = rCCStartMonth;
        this.rccEndYear = rccEndYear;
        this.rCCEndMonth = rCCEndMonth;
        this.rCCTotal = rCCTotal;
        this.rCCCanUseOnDate = rCCCanUseOnDate;
        this.rCCType = rCCType;
        this.replacement = replacement;
    }
}
