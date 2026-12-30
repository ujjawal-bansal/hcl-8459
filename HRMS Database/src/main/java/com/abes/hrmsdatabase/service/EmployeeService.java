package com.abes.hrmsdatabase.service;

import com.abes.hrmsdatabase.model.Employee;
import com.abes.hrmsdatabase.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Employee registerEmployee(Employee employee){
        employeeRepository.save(employee);
        return employee;
    }

    public Employee getEmpById(Long empid){
        return employeeRepository.findById(empid).orElse(null);
    }

    public String deleteById(Long empid){
        if (!employeeRepository.existsById(empid)) {
            return "Employee not found";
        }

        employeeRepository.deleteById(empid);
        return "Employee removed successfully";
    }
}
