package com.example.carboncredit.dto;

import com.example.carboncredit.model.Company;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GetProjectToUpdateDTO {
    private int projectId;
    private String repalcementProjectName;
    private byte[] attachFile;
    private String endDate;
    private String location;
    private double totalReduceCarbonFootprint;
    private String replacementProjectStatus;
    private String certificateNumber;
    private String rpType;
    private int companyId;

    public GetProjectToUpdateDTO(int projectId, String repalcementProjectName, byte[] attachFile, String endDate, String location, double totalReduceCarbonFootprint, String replacementProjectStatus, String certificateNumber, String rpType, int companyId) {
        this.projectId = projectId;
        this.repalcementProjectName = repalcementProjectName;
        this.attachFile = attachFile;
        this.endDate = endDate;
        this.location = location;
        this.totalReduceCarbonFootprint = totalReduceCarbonFootprint;
        this.replacementProjectStatus = replacementProjectStatus;
        this.certificateNumber = certificateNumber;
        this.rpType = rpType;
        this.companyId = companyId;
    }
}
