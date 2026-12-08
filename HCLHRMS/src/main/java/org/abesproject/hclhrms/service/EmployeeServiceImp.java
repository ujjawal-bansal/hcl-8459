package org.abesproject.hclhrms.service;

import org.abesproject.hclhrms.model.Employee;
import org.abesproject.hclhrms.repository.EmployeeRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImp {

    private final EmployeeRepo empRepo;

    public EmployeeServiceImp(EmployeeRepo empRepo) {
        this.empRepo = empRepo;
    }

    public Employee addEmp(Employee emp) {
        return empRepo.save(emp);
    }

    public List<Employee> getAllEmp() {
        return empRepo.findAll();
    }

    public Employee getEmpById(long empId) {
        return empRepo.findById(empId).orElse(null);
    }

    public List<Employee> addEmpBulk(List<Employee> employees) {
        return empRepo.saveAll(employees);
    }

    public String deleteEmpById(long empId) {
        if (!empRepo.existsById(empId)) {
            return "Employee not found with id " + empId;
        }

        empRepo.deleteById(empId);
        return "Employee deleted successfully";
    }

    public String updateEmpById(long empId, String updatedEmail) {
        Employee employee = empRepo.findById(empId).orElse(null);

        if (employee == null) {
            return "Employee not found with id " + empId;
        }

        employee.setEmail(updatedEmail);
        empRepo.save(employee);

        return "Employee updated successfully";
    }
}
