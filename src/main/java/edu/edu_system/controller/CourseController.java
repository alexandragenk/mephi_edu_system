package edu.edu_system.controller;

import edu.edu_system.entity.Course;
import edu.edu_system.entity.CourseModule;
import edu.edu_system.service.CourseService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
  private final CourseService courseService;

  public CourseController(CourseService courseService) {
    this.courseService = courseService;
  }

  @PostMapping
  public ResponseEntity<Course> createCourse(
      @RequestParam String title,
      @RequestParam String description,
      @RequestParam(required = false) Long categoryId,
      @RequestParam Long teacherId) {
    return ResponseEntity.ok(courseService.createCourse(title, description, categoryId, teacherId));
  }

  @GetMapping("/{id}")
  public ResponseEntity<Course> getCourse(@PathVariable Long id) {
    return ResponseEntity.ok(courseService.getCourseById(id));
  }

  @GetMapping
  public ResponseEntity<List<Course>> getAllCourses() {
    return ResponseEntity.ok(courseService.getAllCourses());
  }

  @GetMapping("/category/{categoryId}")
  public ResponseEntity<List<Course>> getCoursesByCategory(@PathVariable Long categoryId) {
    return ResponseEntity.ok(courseService.getCoursesByCategory(categoryId));
  }

  @GetMapping("/teacher/{teacherId}")
  public ResponseEntity<List<Course>> getCoursesByTeacher(@PathVariable Long teacherId) {
    return ResponseEntity.ok(courseService.getCoursesByTeacher(teacherId));
  }

  @PutMapping("/{id}")
  public ResponseEntity<Course> updateCourse(
      @PathVariable Long id,
      @RequestParam String title,
      @RequestParam String description,
      @RequestParam Long teacherId) {
    return ResponseEntity.ok(courseService.updateCourse(id, title, description, teacherId));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
    courseService.deleteCourse(id);
    return ResponseEntity.noContent().build();
  }

  @PostMapping("/{courseId}/modules")
  public ResponseEntity<CourseModule> addModule(
      @PathVariable Long courseId, @RequestParam String title, @RequestParam Integer orderIndex) {
    return ResponseEntity.ok(courseService.addModuleToCourse(courseId, title, orderIndex));
  }

  @GetMapping("/{courseId}/modules")
  public ResponseEntity<List<CourseModule>> getCourseModules(@PathVariable Long courseId) {
    return ResponseEntity.ok(courseService.getCourseModules(courseId));
  }

  @PostMapping("/{courseId}/tags/{tagId}")
  public ResponseEntity<Void> addTagToCourse(
      @PathVariable Long courseId, @PathVariable Long tagId) {
    courseService.addTagToCourse(courseId, tagId);
    return ResponseEntity.ok().build();
  }
}
