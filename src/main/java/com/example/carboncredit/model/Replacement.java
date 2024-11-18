package com.example.carboncredit.model;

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
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Entity
@Table(name = "replacement")
public class Replacement {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int replacementId;
    @Column(length = 255)
    private String replacementName;
    private String replacementCreateOnDate;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "companyId")
    private Company company;

    public Replacement(String replacementName, String replacementCreateOnDate, Company company) {
        this.replacementName = replacementName;
        this.replacementCreateOnDate = replacementCreateOnDate;
        this.company = company;
    }

    public Replacement() {
    }

}
