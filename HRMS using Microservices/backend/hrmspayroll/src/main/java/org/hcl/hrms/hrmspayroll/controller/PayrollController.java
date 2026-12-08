package org.hcl.hrms.hrmspayroll.controller;

import org.hcl.hrms.hrmspayroll.entity.Payroll;
import org.hcl.hrms.hrmspayroll.entity.SalaryStructure;
import org.hcl.hrms.hrmspayroll.service.PayrollService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/payroll")
public class PayrollController {
    private final PayrollService payrollService;

    public PayrollController(PayrollService payrollService) { this.payrollService = payrollService; }

    @PostMapping("/structure")
    public SalaryStructure saveSalaryStructure(@RequestBody SalaryStructure structure) {
        return payrollService.saveSalaryStructure(structure);
    }

    @GetMapping("/structure/{employeeId}")
    public SalaryStructure getSalaryStructure(@PathVariable long employeeId) {
        return payrollService.getSalaryStructure(employeeId);
    }

    @PostMapping("/calculate")
    public Payroll calculate(@RequestParam long employeeId, @RequestParam int month,
                             @RequestParam int year, @RequestParam int totalWorkingDays,
                             @RequestParam int presentDays) {
        return payrollService.calculate(employeeId, month, year, totalWorkingDays, presentDays);
    }

    @GetMapping("/history/{employeeId}")
    public List<Payroll> history(@PathVariable long employeeId) {
        return payrollService.getHistory(employeeId);
    }
}
