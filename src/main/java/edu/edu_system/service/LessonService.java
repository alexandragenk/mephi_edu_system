package edu.edu_system.service;

import edu.edu_system.entity.CourseModule;
import edu.edu_system.entity.Lesson;
import edu.edu_system.repository.LessonRepository;
import edu.edu_system.repository.ModuleRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class LessonService {

  private final LessonRepository lessonRepository;
  private final ModuleRepository moduleRepository;

  public LessonService(LessonRepository lessonRepository, ModuleRepository moduleRepository) {
    this.lessonRepository = lessonRepository;
    this.moduleRepository = moduleRepository;
  }

  public Lesson createLesson(Long moduleId, String title, String content, Integer orderIndex) {
    CourseModule module =
        moduleRepository
            .findById(moduleId)
            .orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Module not found"));

    return lessonRepository.save(new Lesson(module, title, content, orderIndex));
  }

  public Lesson getLesson(Long id) {
    return lessonRepository
        .findById(id)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Lesson not found"));
  }

  public List<Lesson> getLessonsByModule(Long moduleId) {
    return lessonRepository.findByCourseModuleIdOrderByOrderIndexAsc(moduleId);
  }

  public Lesson updateLesson(Long id, String title, String content, Integer orderIndex) {
    Lesson lesson =
        lessonRepository
            .findById(id)
            .orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Lesson not found"));
    if (title != null) {
      lesson.setTitle(title);
    }
    if (content != null) {
      lesson.setContent(content);
    }
    if (orderIndex != null) {
      lesson.setOrderIndex(orderIndex);
    }
    return lessonRepository.save(lesson);
  }

  public void deleteLesson(Long id) {
    Lesson lesson =
        lessonRepository
            .findById(id)
            .orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Lesson not found"));

    lessonRepository.delete(lesson);
  }
}
