package com.example.demo.services;

import com.example.demo.entity.Sample1;
import com.example.demo.repository.Sample1Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class Sample1Service {
    
    @Autowired
    private Sample1Repository sample1Repository;
    
    // Lấy tất cả Sample1
    public List<Sample1> getAllSample1s() {
        return sample1Repository.findAll();
    }
    
    // Lấy Sample1 theo ID
    public Optional<Sample1> getSample1ById(Long id) {
        return sample1Repository.findById(id);
    }
    
    // Tạo Sample1 mới
    public Sample1 createSample1(Sample1 sample1) {
        // Validate dữ liệu
        if (sample1.getTitle() == null || sample1.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Title không được để trống");
        }
        if (sample1.getStatus() == null || sample1.getStatus().trim().isEmpty()) {
            throw new IllegalArgumentException("Status không được để trống");
        }
        
        // Set default values nếu không có
        if (sample1.getPriority() == null) {
            sample1.setPriority(1);
        }
        if (sample1.getCategory() == null || sample1.getCategory().trim().isEmpty()) {
            sample1.setCategory("General");
        }
        
        return sample1Repository.save(sample1);
    }
    
    // Cập nhật Sample1
    public Optional<Sample1> updateSample1(Long id, Sample1 sample1Details) {
        Optional<Sample1> optionalSample1 = sample1Repository.findById(id);
        
        if (optionalSample1.isPresent()) {
            Sample1 sample1 = optionalSample1.get();
            
            // Validate dữ liệu
            if (sample1Details.getTitle() != null && !sample1Details.getTitle().trim().isEmpty()) {
                sample1.setTitle(sample1Details.getTitle());
            }
            if (sample1Details.getDescription() != null) {
                sample1.setDescription(sample1Details.getDescription());
            }
            if (sample1Details.getStatus() != null && !sample1Details.getStatus().trim().isEmpty()) {
                sample1.setStatus(sample1Details.getStatus());
            }
            if (sample1Details.getPriority() != null) {
                sample1.setPriority(sample1Details.getPriority());
            }
            if (sample1Details.getCategory() != null) {
                sample1.setCategory(sample1Details.getCategory());
            }
            
            Sample1 updatedSample1 = sample1Repository.save(sample1);
            return Optional.of(updatedSample1);
        }
        
        return Optional.empty();
    }
    
    // Xóa Sample1
    public boolean deleteSample1(Long id) {
        if (sample1Repository.existsById(id)) {
            sample1Repository.deleteById(id);
            return true;
        }
        return false;
    }
    
    // Tìm kiếm Sample1 theo title
    public List<Sample1> searchByTitle(String title) {
        return sample1Repository.findByTitleContainingIgnoreCase(title);
    }
    
    // Tìm kiếm Sample1 theo status
    public List<Sample1> getByStatus(String status) {
        return sample1Repository.findByStatus(status);
    }
    
    // Tìm kiếm Sample1 theo category
    public List<Sample1> getByCategory(String category) {
        return sample1Repository.findByCategory(category);
    }
    
    // Tìm kiếm Sample1 theo priority
    public List<Sample1> getByPriority(Integer priority) {
        return sample1Repository.findByPriority(priority);
    }
    
    // Tìm kiếm Sample1 theo status và category
    public List<Sample1> getByStatusAndCategory(String status, String category) {
        return sample1Repository.findByStatusAndCategory(status, category);
    }
    
    // Tìm kiếm Sample1 theo title và status
    public List<Sample1> searchByTitleAndStatus(String title, String status) {
        return sample1Repository.findByTitleContainingIgnoreCaseAndStatus(title, status);
    }
    
    // Tìm kiếm Sample1 theo description
    public List<Sample1> searchByDescription(String keyword) {
        return sample1Repository.findByDescriptionContaining(keyword);
    }
    
    // Tìm kiếm Sample1 theo khoảng thời gian
    public List<Sample1> getByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return sample1Repository.findByCreatedAtBetween(startDate, endDate);
    }
    
    // Đếm số lượng Sample1 theo status
    public long countByStatus(String status) {
        return sample1Repository.findByStatus(status).size();
    }
    
    // Lấy Sample1 có priority cao nhất
    public List<Sample1> getHighPrioritySample1s() {
        return sample1Repository.findByPriorityGreaterThan(3);
    }
}
