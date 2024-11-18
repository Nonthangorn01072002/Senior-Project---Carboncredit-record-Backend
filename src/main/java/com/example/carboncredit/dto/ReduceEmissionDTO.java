package com.example.carboncredit.dto;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ReduceEmissionDTO {
    private double reducepoint;
    private int cm;
    private int cy;
    private int lm;
    private int ly;
}
