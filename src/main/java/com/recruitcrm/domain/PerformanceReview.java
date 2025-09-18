package com.recruitcrm.domain;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "performance_review")
public class PerformanceReview {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;
    
    @Column(name = "review_date")
    private LocalDate reviewDate;
    
    private Integer score;
    
    @Column(name = "review_comments")
    private String reviewComments;
    
    // Constructors, getters, and setters
    public PerformanceReview() {}
    
    public PerformanceReview(Employee employee, LocalDate reviewDate, 
                            Integer score, String reviewComments) {
        this.employee = employee;
        this.reviewDate = reviewDate;
        this.score = score;
        this.reviewComments = reviewComments;
    }
    
    // Getters and setters for all fields
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Employee getEmployee() { return employee; }
    public void setEmployee(Employee employee) { this.employee = employee; }
    public LocalDate getReviewDate() { return reviewDate; }
    public void setReviewDate(LocalDate reviewDate) { this.reviewDate = reviewDate; }
    public Integer getScore() { return score; }
    public void setScore(Integer score) { this.score = score; }
    public String getReviewComments() { return reviewComments; }
    public void setReviewComments(String reviewComments) { this.reviewComments = reviewComments; }
}