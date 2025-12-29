package edu.edu_system.repository;

import edu.edu_system.entity.Enrollment;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
  List<Enrollment> findByStudentId(Long studentId);

  List<Enrollment> findByCourseId(Long courseId);

  Optional<Enrollment> findByStudentIdAndCourseId(Long studentId, Long courseId);

  boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);
}
