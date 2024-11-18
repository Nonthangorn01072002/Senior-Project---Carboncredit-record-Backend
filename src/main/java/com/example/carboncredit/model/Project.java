package com.example.carboncredit.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Entity
@Table(name = "project")
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int projectId;

    @Column(length = 255)
    private String repalcementProjectName;


    @Column(length = 100)
    private String attachFile;

    private String startDate;
    private String endDate;

    @Column(length = 255)
    private String location;

    private double totalReduceCarbonFootprint;

    @Column(length = 20)
    private String replacementProjectStatus;

    @Column(length = 25)
    private String certificateNumber;

    private String certificateCanUseOn;

    @Column(length = 50)
    private String rpType;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "companyId")
    private Company company;

    public Project(String repalcementProjectName, String startDate, String endDate, String location, double totalReduceCarbonFootprint, String replacementProjectStatus, String certificateNumber, String certificateCanUseOn, String rpType, Company company) {
        this.repalcementProjectName = repalcementProjectName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.location = location;
        this.totalReduceCarbonFootprint = totalReduceCarbonFootprint;
        this.replacementProjectStatus = replacementProjectStatus;
        this.certificateNumber = certificateNumber;
        this.certificateCanUseOn = certificateCanUseOn;
        this.rpType = rpType;
        this.company = company;
    }
}
