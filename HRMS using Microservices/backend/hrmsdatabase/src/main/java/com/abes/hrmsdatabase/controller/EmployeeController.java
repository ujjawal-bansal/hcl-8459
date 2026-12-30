package com.abes.hrmsdatabase.controller;

import com.abes.hrmsdatabase.model.Employee;
import com.abes.hrmsdatabase.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin("http://localhost:5173")
@RequestMapping("/v1/user/api")
public class EmployeeController {
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping({"", "/"})
    public String msg() { return "Hrms is online"; }

    @PostMapping("/addemp")
    public Employee addEmp(@RequestBody Employee employee) {
        return employeeService.registerEmployee(employee);
    }

    @GetMapping("/findbyid/{empid}")
    public Employee getEmpById(@PathVariable long empid) {
        return employeeService.getEmpById(empid);
    }

    @DeleteMapping("/deletebyid/{empid}")
    public String deleteById(@PathVariable long empid) {
        return employeeService.deleteById(empid);
    }
}
