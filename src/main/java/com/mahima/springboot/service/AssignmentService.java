package com.mahima.springboot.service;

import com.mahima.springboot.model.Assignment;
import java.util.List;

public interface AssignmentService {
    Assignment saveAssignment(Assignment assignment);
    List<Assignment> getAllAssignments();
}
