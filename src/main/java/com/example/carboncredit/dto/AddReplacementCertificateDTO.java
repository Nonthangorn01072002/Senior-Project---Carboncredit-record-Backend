package com.example.carboncredit.dto;

import com.example.carboncredit.model.Replacement;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddReplacementCertificateDTO {
    private String name;
    private double carbonCreditTotal;
    private String certificategetDate;
    private String createOnDate;
    private String rBCType;
    private int companyId;
    private byte[] certificateImage;
}
