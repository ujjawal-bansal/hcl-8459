package org.abesproject.hclhrms.model;

import jakarta.persistence.*;
import org.hibernate.annotations.Audited;

@Entity
@Table
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long empId;

    @Column(nullable = false)
    private String empName;
    private String designation;
    private String progStack;
    @Column(unique = true)
    private String email;

    public Employee() {}

    public Employee(Long empId, String empName, String designation, String progStack, String email) {
        this.empId = empId;
        this.empName = empName;
        this.designation = designation;
        this.progStack = progStack;
        this.email = email;
    }

    public Long getEmpId() {
        return empId;
    }

    public void setEmpId(Long empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getProgStack() {
        return progStack;
    }

    public void setProgStack(String progStack) {
        this.progStack = progStack;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}


