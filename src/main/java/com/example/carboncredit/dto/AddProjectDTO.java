package com.example.carboncredit.dto;

import com.example.carboncredit.model.Company;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddProjectDTO {
    private String replacementProjectName;
    private byte[] attachFile;
    private String startDate;
    private String endDate;
    private String location;
    private double totalReduceCarbonFootprint;
    private String replacementProjectStatus;
    private String certificateNumber;
    private String certificateCanUseOn;
    private String rpType;
    private int companyId;
}
