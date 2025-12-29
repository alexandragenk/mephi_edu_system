package edu.edu_system.repository;

import edu.edu_system.entity.CourseModule;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ModuleRepository extends JpaRepository<CourseModule, Long> {
  List<CourseModule> findByCourseIdOrderByOrderIndex(Long courseId);
}
