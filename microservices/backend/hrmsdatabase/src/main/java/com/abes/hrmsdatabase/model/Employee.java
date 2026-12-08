package com.abes.hrmsdatabase.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employee {
    @Id
    @JsonProperty("empId")
    @JsonAlias("id")
    private Long id;

    @JsonProperty("empName")
    @JsonAlias("name")
    private String name;

    private String dept;
    private String designation;

    @JsonProperty("stack")
    @JsonAlias("progStack")
    private String progStack;

    private String email;

    public Employee() { }

    public Employee(Long id, String progStack, String dept, String name) {
        this.id = id;
        this.progStack = progStack;
        this.dept = dept;
        this.name = name;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDept() { return dept; }
    public void setDept(String dept) { this.dept = dept; }
    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }
    public String getProgStack() { return progStack; }
    public void setProgStack(String progStack) { this.progStack = progStack; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
