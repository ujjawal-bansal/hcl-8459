package org.abes.hrms.controller;

import org.abes.hrms.service.CalculationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

    private final CalculationService calculations;

    public EmployeeController(CalculationService calculations) {
        this.calculations = calculations;
    }

    @GetMapping("/")
    public String welcome() {
        return "<h2 style='color:red'>  Welcome to HRMS Application!</h2>";
    }

    @GetMapping("/add")
    public int sum() {
        return calculations.sum();
    }

    @GetMapping("/SqRoot")
    public double getSqRoot() {
        return calculations.squareRoot();
    }
}
