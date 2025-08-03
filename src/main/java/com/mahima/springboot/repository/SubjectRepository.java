package com.mahima.springboot.repository;

import com.mahima.springboot.model.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepository extends JpaRepository<Subject, Long> {
    Subject findByNameIgnoreCase(String name); // ✅ Add this method
}
