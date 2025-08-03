package com.mahima.springboot.controller;

import com.mahima.springboot.dto.AssignmentRequest;
import com.mahima.springboot.model.Assignment;
import com.mahima.springboot.model.Subject;
import com.mahima.springboot.repository.AssignmentRepository;
import com.mahima.springboot.repository.SubjectRepository;
import com.mahima.springboot.service.AssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/assignments")
@CrossOrigin(origins = "*")
public class AssignmentController {

    @Autowired
    private AssignmentService assignmentService;

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private AssignmentRepository assignmentRepository;

    // ✅ Add assignment with proper subject association
    @PostMapping
    public Assignment addAssignment(@RequestBody AssignmentRequest request) {
        Subject subject = subjectRepository.findByNameIgnoreCase(request.getSubjectName());
        if (subject == null) {
            throw new RuntimeException("Subject not found: " + request.getSubjectName());
        }

        Assignment assignment = new Assignment();
        assignment.setTitle(request.getTitle());
        assignment.setDueDate(LocalDate.parse(request.getDueDate()));
        assignment.setSubject(subject);

        return assignmentRepository.save(assignment);
    }

    // ✅ Get all assignments
    @GetMapping
    public List<Assignment> getAllAssignments() {
        return assignmentService.getAllAssignments();
    }

    // ✅ Delete assignment by ID
    @DeleteMapping("/{id}")
    public void deleteAssignment(@PathVariable Long id) {
        if (!assignmentRepository.existsById(id)) {
            throw new RuntimeException("Assignment not found with id: " + id);
        }
        assignmentRepository.deleteById(id);
    }
}
