package edu.edu_system.controller;

import edu.edu_system.entity.Course;
import edu.edu_system.entity.Enrollment;
import edu.edu_system.service.EnrollmentService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {
  private final EnrollmentService enrollmentService;

  public EnrollmentController(EnrollmentService enrollmentService) {
    this.enrollmentService = enrollmentService;
  }

  @PostMapping
  public ResponseEntity<Enrollment> enrollStudent(
      @RequestParam Long courseId, @RequestParam Long studentId) {
    return ResponseEntity.ok(enrollmentService.enrollStudent(courseId, studentId));
  }

  @DeleteMapping
  public ResponseEntity<Void> unenrollStudent(
      @RequestParam Long courseId, @RequestParam Long studentId) {
    enrollmentService.unenrollStudent(courseId, studentId);
    return ResponseEntity.noContent().build();
  }

  @GetMapping("/student/{studentId}")
  public ResponseEntity<List<Enrollment>> getStudentEnrollments(@PathVariable Long studentId) {
    return ResponseEntity.ok(enrollmentService.getStudentEnrollments(studentId));
  }

  @GetMapping("/course/{courseId}")
  public ResponseEntity<List<Enrollment>> getCourseEnrollments(@PathVariable Long courseId) {
    return ResponseEntity.ok(enrollmentService.getCourseEnrollments(courseId));
  }

  @GetMapping("/student/{studentId}/courses")
  public ResponseEntity<List<Course>> getStudentCourses(@PathVariable Long studentId) {
    return ResponseEntity.ok(enrollmentService.getStudentCourses(studentId));
  }

  @GetMapping("/check")
  public ResponseEntity<Boolean> isStudentEnrolled(
      @RequestParam Long courseId, @RequestParam Long studentId) {
    return ResponseEntity.ok(enrollmentService.isStudentEnrolled(courseId, studentId));
  }
}
