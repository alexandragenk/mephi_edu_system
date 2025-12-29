package edu.edu_system.controller;

import edu.edu_system.entity.Assignment;
import edu.edu_system.entity.Submission;
import edu.edu_system.service.AssignmentService;
import java.time.LocalDate;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/assignments")
public class AssignmentController {
  private final AssignmentService assignmentService;

  public AssignmentController(AssignmentService assignmentService) {
    this.assignmentService = assignmentService;
  }

  @PostMapping
  public ResponseEntity<Assignment> createAssignment(
      @RequestParam Long lessonId,
      @RequestParam String title,
      @RequestParam String description,
      @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dueDate,
      @RequestParam Integer maxScore) {
    return ResponseEntity.ok(
        assignmentService.createAssignment(lessonId, title, description, dueDate, maxScore));
  }

  @GetMapping("/{id}")
  public ResponseEntity<Assignment> getAssignment(@PathVariable Long id) {
    return ResponseEntity.ok(assignmentService.getAssignmentById(id));
  }

  @GetMapping("/lesson/{lessonId}")
  public ResponseEntity<List<Assignment>> getAssignmentsByLesson(@PathVariable Long lessonId) {
    return ResponseEntity.ok(assignmentService.getAssignmentsByLesson(lessonId));
  }

  @GetMapping("/course/{courseId}")
  public ResponseEntity<List<Assignment>> getAssignmentsByCourse(@PathVariable Long courseId) {
    return ResponseEntity.ok(assignmentService.getAssignmentsByCourse(courseId));
  }

  @PostMapping("/{assignmentId}/submit")
  public ResponseEntity<Submission> submitAssignment(
      @PathVariable Long assignmentId, @RequestParam Long studentId, @RequestParam String content) {
    return ResponseEntity.ok(assignmentService.submitAssignment(assignmentId, studentId, content));
  }

  @PutMapping("/submissions/{submissionId}/grade")
  public ResponseEntity<Void> gradeSubmission(
      @PathVariable Long submissionId,
      @RequestParam Integer score,
      @RequestParam(required = false) String feedback) {
    assignmentService.gradeSubmission(submissionId, score, feedback);
    return ResponseEntity.ok().build();
  }

  @GetMapping("/{assignmentId}/submissions")
  public ResponseEntity<List<Submission>> getSubmissionsByAssignment(
      @PathVariable Long assignmentId) {
    return ResponseEntity.ok(assignmentService.getSubmissionsByAssignment(assignmentId));
  }

  @GetMapping("/submissions/student/{studentId}")
  public ResponseEntity<List<Submission>> getSubmissionsByStudent(@PathVariable Long studentId) {
    return ResponseEntity.ok(assignmentService.getSubmissionsByStudent(studentId));
  }
}
