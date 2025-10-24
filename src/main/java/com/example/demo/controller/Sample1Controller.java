package com.example.demo.controller;

import com.example.demo.entity.Sample1;
import com.example.demo.services.Sample1Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/sample1")
@CrossOrigin(origins = "*")
public class Sample1Controller {
    
    @Autowired
    private Sample1Service sample1Service;
    
    // GET /api/sample1 - Lấy tất cả Sample1
    @GetMapping
    public ResponseEntity<List<Sample1>> getAllSample1s() {
        List<Sample1> sample1s = sample1Service.getAllSample1s();
        return ResponseEntity.ok(sample1s);
    }
    
    // GET /api/sample1/{id} - Lấy Sample1 theo ID
    @GetMapping("/{id}")
    public ResponseEntity<Sample1> getSample1ById(@PathVariable Long id) {
        Optional<Sample1> sample1 = sample1Service.getSample1ById(id);
        return sample1.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }
    
    // POST /api/sample1 - Tạo Sample1 mới
    @PostMapping
    public ResponseEntity<?> createSample1(@RequestBody Sample1 sample1) {
        try {
            Sample1 savedSample1 = sample1Service.createSample1(sample1);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedSample1);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("Lỗi: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                               .body("Lỗi server: " + e.getMessage());
        }
    }
    
    // PUT /api/sample1/{id} - Cập nhật Sample1
    @PutMapping("/{id}")
    public ResponseEntity<?> updateSample1(@PathVariable Long id, @RequestBody Sample1 sample1Details) {
        try {
            Optional<Sample1> updatedSample1 = sample1Service.updateSample1(id, sample1Details);
            if (updatedSample1.isPresent()) {
                return ResponseEntity.ok(updatedSample1.get());
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                               .body("Lỗi server: " + e.getMessage());
        }
    }
    
    // DELETE /api/sample1/{id} - Xóa Sample1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSample1(@PathVariable Long id) {
        boolean deleted = sample1Service.deleteSample1(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    // GET /api/sample1/search/title?q={title} - Tìm kiếm theo title
    @GetMapping("/search/title")
    public ResponseEntity<List<Sample1>> searchByTitle(@RequestParam String q) {
        List<Sample1> sample1s = sample1Service.searchByTitle(q);
        return ResponseEntity.ok(sample1s);
    }
    
    // GET /api/sample1/search/description?q={keyword} - Tìm kiếm theo description
    @GetMapping("/search/description")
    public ResponseEntity<List<Sample1>> searchByDescription(@RequestParam String q) {
        List<Sample1> sample1s = sample1Service.searchByDescription(q);
        return ResponseEntity.ok(sample1s);
    }
    
    // GET /api/sample1/status/{status} - Lấy Sample1 theo status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Sample1>> getByStatus(@PathVariable String status) {
        List<Sample1> sample1s = sample1Service.getByStatus(status);
        return ResponseEntity.ok(sample1s);
    }
    
    // GET /api/sample1/category/{category} - Lấy Sample1 theo category
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Sample1>> getByCategory(@PathVariable String category) {
        List<Sample1> sample1s = sample1Service.getByCategory(category);
        return ResponseEntity.ok(sample1s);
    }
    
    // GET /api/sample1/priority/{priority} - Lấy Sample1 theo priority
    @GetMapping("/priority/{priority}")
    public ResponseEntity<List<Sample1>> getByPriority(@PathVariable Integer priority) {
        List<Sample1> sample1s = sample1Service.getByPriority(priority);
        return ResponseEntity.ok(sample1s);
    }
    
    // GET /api/sample1/filter - Lọc Sample1 theo nhiều tiêu chí
    @GetMapping("/filter")
    public ResponseEntity<List<Sample1>> filterSample1s(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Integer priority,
            @RequestParam(required = false) String title) {
        
        List<Sample1> sample1s;
        
        if (status != null && category != null) {
            sample1s = sample1Service.getByStatusAndCategory(status, category);
        } else if (title != null && status != null) {
            sample1s = sample1Service.searchByTitleAndStatus(title, status);
        } else if (status != null) {
            sample1s = sample1Service.getByStatus(status);
        } else if (category != null) {
            sample1s = sample1Service.getByCategory(category);
        } else if (priority != null) {
            sample1s = sample1Service.getByPriority(priority);
        } else if (title != null) {
            sample1s = sample1Service.searchByTitle(title);
        } else {
            sample1s = sample1Service.getAllSample1s();
        }
        
        return ResponseEntity.ok(sample1s);
    }
    
    // GET /api/sample1/high-priority - Lấy Sample1 có priority cao
    @GetMapping("/high-priority")
    public ResponseEntity<List<Sample1>> getHighPrioritySample1s() {
        List<Sample1> sample1s = sample1Service.getHighPrioritySample1s();
        return ResponseEntity.ok(sample1s);
    }
    
    // GET /api/sample1/count/status/{status} - Đếm số lượng theo status
    @GetMapping("/count/status/{status}")
    public ResponseEntity<Long> countByStatus(@PathVariable String status) {
        long count = sample1Service.countByStatus(status);
        return ResponseEntity.ok(count);
    }
    
    // GET /api/sample1/date-range - Lấy Sample1 theo khoảng thời gian
    @GetMapping("/date-range")
    public ResponseEntity<List<Sample1>> getByDateRange(
            @RequestParam String startDate,
            @RequestParam String endDate) {
        try {
            LocalDateTime start = LocalDateTime.parse(startDate);
            LocalDateTime end = LocalDateTime.parse(endDate);
            List<Sample1> sample1s = sample1Service.getByDateRange(start, end);
            return ResponseEntity.ok(sample1s);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
