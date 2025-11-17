package com.example.calculator.Dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CalculationDTO {
    private double number1;
    private double number2;
    private String operation;
}
