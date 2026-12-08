package org.abesproject.hclhrms.controller;

import org.abesproject.hclhrms.model.Employee;
import org.abesproject.hclhrms.service.EmployeeServiceImp;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:5174"})
public class EmployeeController {

    private final EmployeeServiceImp empServiceImp;

    public EmployeeController(EmployeeServiceImp empServiceImp) {
        this.empServiceImp = empServiceImp;

    }

    @GetMapping("/")
    public String welcomeMsg() {
        return "Welcome to HCLHRMS";
    }

    @PostMapping("/addemp")
    public Employee addNewEmp(@RequestBody Employee employee) {
        return empServiceImp.addEmp(employee);
    }

    @GetMapping("/getemp")
    public List<Employee> getEmp() {
        return empServiceImp.getAllEmp();
    }

    @GetMapping("/getempbyid")
    public Employee getEmpById(@RequestParam long empId) {
        return empServiceImp.getEmpById(empId);
    }

    @PostMapping("/addbulkemps")
    public List<Employee> addBulkEmps(
            @RequestBody List<Employee> employees) {
        return empServiceImp.addEmpBulk(employees);
    }

    @DeleteMapping("/deletebyid")
    public String deleteById(@RequestParam long empId) {
        return empServiceImp.deleteEmpById(empId);
    }

    @PutMapping("/updatebyid")
    public String updateById(
            @RequestParam long empId,
            @RequestParam String updatedEmail) {
        return empServiceImp.updateEmpById(empId, updatedEmail);
    }
}
