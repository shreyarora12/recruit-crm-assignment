package com.recruitcrm.repository;

import com.recruitcrm.domain.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long>, JpaSpecificationExecutor<Employee> {
    
    @Query("SELECT e FROM Employee e LEFT JOIN FETCH e.department LEFT JOIN FETCH e.performanceReviews " +
           "LEFT JOIN FETCH e.employeeProjects ep LEFT JOIN FETCH ep.project WHERE e.id = :id")
    Employee findEmployeeWithDetails(@Param("id") Long id);
}