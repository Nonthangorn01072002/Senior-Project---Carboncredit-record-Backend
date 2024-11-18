package com.example.carboncredit.dto;

import com.example.carboncredit.model.Company;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProjectDTO {
    private String repalcementProjectName;
    private byte[] attachFile;
    private String startDate;
    private String endDate;
    private String location;
    private double totalReduceCarbonFootprint;
    private String replacementProjectStatus;
    private String certificateNumber;
    private String certificateCanUseOn;
    private String rpType;
    private Company company;

    public ProjectDTO(String repalcementProjectName, byte[] attachFile, String startDate, String endDate, String location, double totalReduceCarbonFootprint, String replacementProjectStatus, String certificateNumber, String certificateCanUseOn, String rpType, Company company) {
        this.repalcementProjectName = repalcementProjectName;
        this.attachFile = attachFile;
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
