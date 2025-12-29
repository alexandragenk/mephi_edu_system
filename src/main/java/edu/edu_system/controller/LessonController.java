package edu.edu_system.controller;

import edu.edu_system.entity.Lesson;
import edu.edu_system.service.LessonService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/lessons")
public class LessonController {
  private final LessonService lessonService;

  public LessonController(LessonService lessonService) {
    this.lessonService = lessonService;
  }

  @PostMapping
  public Lesson createLesson(
      @RequestParam Long moduleId,
      @RequestParam String title,
      @RequestParam(required = false) String content,
      @RequestParam(required = false) Integer orderIndex) {
    return lessonService.createLesson(moduleId, title, content, orderIndex);
  }

  @GetMapping("/{id}")
  public Lesson getLesson(@PathVariable Long id) {
    return lessonService.getLesson(id);
  }

  @GetMapping("/module/{moduleId}")
  public List<Lesson> getLessonsByModule(@PathVariable Long moduleId) {
    return lessonService.getLessonsByModule(moduleId);
  }

  @PostMapping("/{id}/add")
  public Lesson updateLesson(
      @PathVariable Long id,
      @RequestParam(required = false) String title,
      @RequestParam(required = false) String content,
      @RequestParam(required = false) Integer orderIndex) {
    return lessonService.updateLesson(id, title, content, orderIndex);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteLesson(@PathVariable Long id) {
    lessonService.deleteLesson(id);
    return ResponseEntity.noContent().build();
  }
}
