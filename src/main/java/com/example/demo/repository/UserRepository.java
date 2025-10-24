package com.example.demo.repository;

import com.example.demo.entity.User;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // Tìm user theo email
    Optional<User> findByEmail(String email);
    // Tìm user theo tên (case insensitive)
    List<User> findByNameContainingIgnoreCase(String name);
    
    // Tìm user theo độ tuổi
    List<User> findByAge(Integer age);
    
    // Tìm user có độ tuổi lớn hơn
    List<User> findByAgeGreaterThan(Integer age);
}
