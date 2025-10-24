package com.example.demo.repository;

import com.example.demo.entity.Sample1;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Sample1Repository extends JpaRepository<Sample1, Long> {
    
    // Tìm Sample1 theo title (case insensitive)
    List<Sample1> findByTitleContainingIgnoreCase(String title);
    
    // Tìm Sample1 theo status
    List<Sample1> findByStatus(String status);
    
    // Tìm Sample1 theo category
    List<Sample1> findByCategory(String category);
    
    // Tìm Sample1 theo priority
    List<Sample1> findByPriority(Integer priority);
    
    // Tìm Sample1 có priority lớn hơn
    List<Sample1> findByPriorityGreaterThan(Integer priority);
    
    // Tìm Sample1 theo status và category
    List<Sample1> findByStatusAndCategory(String status, String category);
    
    // Tìm Sample1 theo title và status
    List<Sample1> findByTitleContainingIgnoreCaseAndStatus(String title, String status);
    
    // Custom query để tìm Sample1 theo description chứa từ khóa
    @Query("SELECT s FROM Sample1 s WHERE s.description LIKE %:keyword%")
    List<Sample1> findByDescriptionContaining(@Param("keyword") String keyword);
    
    // Custom query để tìm Sample1 theo khoảng thời gian tạo
    @Query("SELECT s FROM Sample1 s WHERE s.createdAt BETWEEN :startDate AND :endDate")
    List<Sample1> findByCreatedAtBetween(@Param("startDate") java.time.LocalDateTime startDate, 
                                        @Param("endDate") java.time.LocalDateTime endDate);
}
