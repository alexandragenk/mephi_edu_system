package edu.edu_system.repository;

import edu.edu_system.entity.Assignment;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AssignmentRepository extends JpaRepository<Assignment, Long> {
  List<Assignment> findByLessonId(Long lessonId);

  @Query("SELECT a FROM Assignment a JOIN a.lesson l WHERE l.courseModule.course.id = :courseId")
  List<Assignment> findByCourseId(@Param("courseId") Long courseId);
}
