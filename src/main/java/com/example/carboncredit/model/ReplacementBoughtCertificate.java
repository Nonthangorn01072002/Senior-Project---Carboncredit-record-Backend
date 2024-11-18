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
@Table(name = "replacementBoughtCertificate")
public class ReplacementBoughtCertificate {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int certificateId;
    private double carboonCreditTotal;
    private String certificategetDate;

    @Column(length = 100)
    private String certificateImage;

    @Column(length = 20)
    private String rBCType;

    @ManyToOne
    @JoinColumn(name = "replacementId")
    private Replacement replacement;
}
