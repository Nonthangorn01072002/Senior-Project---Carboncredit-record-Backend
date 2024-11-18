package com.example.carboncredit.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class RemainingCertificateDTO {
    private double remainingCertificate;
    private String remainingCertificateName;

    public RemainingCertificateDTO(double remainingCertificate, String remainingCertificateName) {
        this.remainingCertificate = remainingCertificate;
        this.remainingCertificateName = remainingCertificateName;
    }
}
