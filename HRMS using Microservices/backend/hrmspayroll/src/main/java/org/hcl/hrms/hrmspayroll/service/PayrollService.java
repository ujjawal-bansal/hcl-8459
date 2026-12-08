package org.hcl.hrms.hrmspayroll.service;

import org.hcl.hrms.hrmspayroll.entity.Payroll;
import org.hcl.hrms.hrmspayroll.entity.SalaryStructure;
import org.hcl.hrms.hrmspayroll.repository.PayrollRepository;
import org.hcl.hrms.hrmspayroll.repository.SalaryStructureRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PayrollService {
    private final SalaryStructureRepository salaryStructureRepository;
    private final PayrollRepository payrollRepository;

    public PayrollService(SalaryStructureRepository salaryStructureRepository,
                          PayrollRepository payrollRepository) {
        this.salaryStructureRepository = salaryStructureRepository;
        this.payrollRepository = payrollRepository;
    }

    public SalaryStructure saveSalaryStructure(SalaryStructure structure) {
        if (structure.getEmployeeId() == null) throw badRequest("employeeId is required");
        requireNonNegative(structure.getBasicSalary(), "basicSalary");
        requireNonNegative(structure.getHra(), "hra");
        requireNonNegative(structure.getOtherAllowance(), "otherAllowance");
        requireNonNegative(structure.getPf(), "pf");
        requireNonNegative(structure.getEsi(), "esi");
        return salaryStructureRepository.save(structure);
    }

    public SalaryStructure getSalaryStructure(long employeeId) {
        return salaryStructureRepository.findById(employeeId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Salary structure not found"));
    }

    public Payroll calculate(long employeeId, int month, int year, int totalWorkingDays, int presentDays) {
        validateCalculation(month, year, totalWorkingDays, presentDays);
        SalaryStructure structure = getSalaryStructure(employeeId);
        BigDecimal gross = structure.getBasicSalary().add(structure.getHra()).add(structure.getOtherAllowance()).setScale(2, RoundingMode.HALF_UP);
        int absentDays = totalWorkingDays - presentDays;
        BigDecimal deduction = gross.multiply(BigDecimal.valueOf(absentDays))
                .divide(BigDecimal.valueOf(totalWorkingDays), 2, RoundingMode.HALF_UP);
        BigDecimal net = gross.subtract(deduction).subtract(structure.getPf()).subtract(structure.getEsi()).setScale(2, RoundingMode.HALF_UP);

        Payroll payroll = new Payroll();
        payroll.setEmployeeId(employeeId);
        payroll.setMonth(month);
        payroll.setYear(year);
        payroll.setTotalWorkingDays(totalWorkingDays);
        payroll.setPresentDays(presentDays);
        payroll.setAbsentDays(absentDays);
        payroll.setGrossSalary(gross);
        payroll.setAbsentDeduction(deduction);
        payroll.setPf(structure.getPf());
        payroll.setEsi(structure.getEsi());
        payroll.setNetSalary(net);
        payroll.setCalculatedAt(LocalDateTime.now());
        return payrollRepository.save(payroll);
    }

    public List<Payroll> getHistory(long employeeId) {
        return payrollRepository.findByEmployeeIdOrderByYearDescMonthDesc(employeeId);
    }

    private void validateCalculation(int month, int year, int totalWorkingDays, int presentDays) {
        if (month < 1 || month > 12) throw badRequest("month must be between 1 and 12");
        if (year < 1) throw badRequest("year must be positive");
        if (totalWorkingDays < 1) throw badRequest("totalWorkingDays must be at least 1");
        if (presentDays < 0 || presentDays > totalWorkingDays) throw badRequest("presentDays must be between 0 and totalWorkingDays");
    }

    private void requireNonNegative(BigDecimal value, String field) {
        if (value == null || value.signum() < 0) throw badRequest(field + " must be zero or greater");
    }

    private ResponseStatusException badRequest(String message) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
    }
}
