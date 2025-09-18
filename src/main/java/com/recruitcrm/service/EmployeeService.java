package com.recruitcrm.service;

import com.recruitcrm.domain.Employee;
import com.recruitcrm.domain.PerformanceReview;
import com.recruitcrm.repository.EmployeeRepository;
import com.recruitcrm.repository.PerformanceReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import javax.persistence.criteria.Join;
import javax.persistence.criteria.Predicate;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private PerformanceReviewRepository performanceReviewRepository;
    
    public List<Employee> getEmployeesWithFilters(LocalDate reviewDate, Integer score, 
                                                 List<String> departments, List<String> projects) {
        Specification<Employee> specification = (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();
            
            // Filter by performance review date and score
            if (reviewDate != null && score != null) {
                Join<Employee, PerformanceReview> reviewJoin = root.join("performanceReviews");
                predicates.add(criteriaBuilder.equal(reviewJoin.get("reviewDate"), reviewDate));
                predicates.add(criteriaBuilder.equal(reviewJoin.get("score"), score));
            }
            
            // Filter by departments (multiple contains filter)
            if (departments != null && !departments.isEmpty()) {
                List<Predicate> departmentPredicates = new ArrayList<>();
                for (String department : departments) {
                    departmentPredicates.add(criteriaBuilder.like(
                        root.get("department").get("name"), "%" + department + "%"));
                }
                predicates.add(criteriaBuilder.or(departmentPredicates.toArray(new Predicate[0])));
            }
            
            // Filter by projects (multiple contains filter)
            if (projects != null && !projects.isEmpty()) {
                Join<Employee, com.recruitcrm.domain.EmployeeProject> employeeProjectJoin = root.join("employeeProjects");
                Join<com.recruitcrm.domain.EmployeeProject, com.recruitcrm.domain.Project> projectJoin = employeeProjectJoin.join("project");
                
                List<Predicate> projectPredicates = new ArrayList<>();
                for (String project : projects) {
                    projectPredicates.add(criteriaBuilder.like(projectJoin.get("name"), "%" + project + "%"));
                }
                predicates.add(criteriaBuilder.or(projectPredicates.toArray(new Predicate[0])));
            }
            
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
        
        return employeeRepository.findAll(specification);
    }
    
    public Employee getEmployeeDetails(Long id) {
        Employee employee = employeeRepository.findEmployeeWithDetails(id);
        
        if (employee != null) {
            // Get last 3 performance reviews
            List<PerformanceReview> lastThreeReviews = 
                performanceReviewRepository.findTop3ByEmployeeIdOrderByReviewDateDesc(id);
            employee.setPerformanceReviews(lastThreeReviews);
        }
        
        return employee;
    }
}