package com.recruitcrm.domain;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "employee_project")
public class EmployeeProject {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;
    
    @ManyToOne
    @JoinColumn(name = "project_id")
    private Project project;
    
    @Column(name = "assigned_date")
    private LocalDate assignedDate;
    
    private String role;
    
    // Constructors, getters, and setters
    public EmployeeProject() {}
    
    public EmployeeProject(Employee employee, Project project, 
                          LocalDate assignedDate, String role) {
        this.employee = employee;
        this.project = project;
        this.assignedDate = assignedDate;
        this.role = role;
    }
    
    // Getters and setters for all fields
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Employee getEmployee() { return employee; }
    public void setEmployee(Employee employee) { this.employee = employee; }
    public Project getProject() { return project; }
    public void setProject(Project project) { this.project = project; }
    public LocalDate getAssignedDate() { return assignedDate; }
    public void setAssignedDate(LocalDate assignedDate) { this.assignedDate = assignedDate; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}