package com.example.calculator.Controller;

import com.example.calculator.Dto.CalculationDTO;
import com.example.calculator.Entity.Calculation;
import com.example.calculator.Service.CalculatorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/calculator")
public class CalculatorController {

    private final CalculatorService calculatorService;

    public CalculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    @GetMapping
    public String showCalculator(Model model) {
        model.addAttribute("calculationDTO", new CalculationDTO());
        model.addAttribute("history", calculatorService.getAllCalculations());
        return "calculator";
    }

    @PostMapping("/compute")
    public String compute(@ModelAttribute CalculationDTO calculationDTO, Model model) {
        Calculation result = calculatorService.calculateAndSave(calculationDTO);
        model.addAttribute("calculationDTO", new CalculationDTO());
        model.addAttribute("result", result);
        model.addAttribute("history", calculatorService.getAllCalculations());
        return "calculator";
    }
}
