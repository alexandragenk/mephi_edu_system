package edu.edu_system.repository;

import edu.edu_system.entity.CourseReview;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseReviewRepository extends JpaRepository<CourseReview, Long> {
  List<CourseReview> findByCourseId(Long courseId);

  List<CourseReview> findByStudentId(Long studentId);
}
