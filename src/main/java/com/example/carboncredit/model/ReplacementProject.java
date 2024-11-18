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
@Table(name = "replacementProject")
public class ReplacementProject {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int replacementprojectId;

    private double carbonCreditTotal;

    @OneToOne
    @JoinColumn(name = "projectId")
    private Project project;

    @ManyToOne
    @JoinColumn(name="replacementId")
    private Replacement replacement;

    public ReplacementProject(double carbonCreditTotal, Project project, Replacement replacement) {
        this.carbonCreditTotal = carbonCreditTotal;
        this.project = project;
        this.replacement = replacement;
    }
}
