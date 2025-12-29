package edu.edu_system.repository;

import edu.edu_system.entity.Course;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
  List<Course> findByCategoryId(Long categoryId);

  List<Course> findByTeacherId(Long teacherId);
}
