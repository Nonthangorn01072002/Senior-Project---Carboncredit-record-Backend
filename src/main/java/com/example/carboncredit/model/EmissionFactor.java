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
@Table(name = "emissionFactor")
public class EmissionFactor {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int emissionFactId;
    @Column(length = 100)
    private String emissionFactName;
    @Column(length = 100)
    private String emissionFactTypeName;
    @Column(length = 100)
    private String unit;
    private Double factorValue;

}
