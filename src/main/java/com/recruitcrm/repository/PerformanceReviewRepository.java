package com.recruitcrm.repository;

import com.recruitcrm.domain.PerformanceReview;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PerformanceReviewRepository extends JpaRepository<PerformanceReview, Long> {
    
    List<PerformanceReview> findByEmployeeIdAndReviewDate(Long employeeId, LocalDate reviewDate);
    
    @Query("SELECT pr FROM PerformanceReview pr WHERE pr.employee.id = :employeeId ORDER BY pr.reviewDate DESC")
    List<PerformanceReview> findTop3ByEmployeeIdOrderByReviewDateDesc(@Param("employeeId") Long employeeId);
}