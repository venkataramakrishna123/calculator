package org.example;

import org.example.CalculatorResponse;
import org.example.CalculatorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/calc")
public class CalculatorController {

    private final CalculatorService calculatorService;

    public CalculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    @GetMapping("/add")
    public CalculatorResponse add(@RequestParam double a, @RequestParam double b) {
        return new CalculatorResponse("add", a, b, calculatorService.add(a, b), "Addition successful");
    }

    @GetMapping("/subtract")
    public CalculatorResponse subtract(@RequestParam double a, @RequestParam double b) {
        return new CalculatorResponse("subtract", a, b, calculatorService.subtract(a, b), "Subtraction successful");
    }

    @GetMapping("/multiply")
    public CalculatorResponse multiply(@RequestParam double a, @RequestParam double b) {
        return new CalculatorResponse("multiply", a, b, calculatorService.multiply(a, b), "Multiplication successful");
    }

    @GetMapping("/divide")
    public CalculatorResponse divide(@RequestParam double a, @RequestParam double b) {
        return new CalculatorResponse("divide", a, b, calculatorService.divide(a, b), "Division successful");
    }
}