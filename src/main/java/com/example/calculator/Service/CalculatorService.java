package com.example.calculator.Service;

import com.example.calculator.Dto.CalculationDTO;
import com.example.calculator.Entity.Calculation;
import com.example.calculator.Repository.CalculationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CalculatorService {

    private final CalculationRepository calculationRepository;

    public CalculatorService(CalculationRepository calculationRepository) {
        this.calculationRepository = calculationRepository;
    }

    public Calculation calculateAndSave(CalculationDTO dto) {
        double result = switch (dto.getOperation()) {
            case "add" -> dto.getNumber1() + dto.getNumber2();
            case "subtract" -> dto.getNumber1() - dto.getNumber2();
            case "multiply" -> dto.getNumber1() * dto.getNumber2();
            case "divide" -> dto.getNumber2() != 0 ? dto.getNumber1() / dto.getNumber2() : 0;
            default -> 0;
        };

        Calculation calculation = new Calculation(dto.getNumber1(), dto.getNumber2(), dto.getOperation(), result);
        return calculationRepository.save(calculation);
    }

    public List<Calculation> getAllCalculations() {
        return calculationRepository.findAll();
    }
}
