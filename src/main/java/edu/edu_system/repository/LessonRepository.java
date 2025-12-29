package edu.edu_system.repository;

import edu.edu_system.entity.Lesson;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LessonRepository extends JpaRepository<Lesson, Long> {
  List<Lesson> findByCourseModuleIdOrderByOrderIndexAsc(Long courseModuleId);
}
