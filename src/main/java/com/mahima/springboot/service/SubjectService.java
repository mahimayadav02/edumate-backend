package com.mahima.springboot.service;

import com.mahima.springboot.model.Subject;
import java.util.List;

public interface SubjectService {
    Subject saveSubject(Subject subject);
    List<Subject> getAllSubjects();
}
