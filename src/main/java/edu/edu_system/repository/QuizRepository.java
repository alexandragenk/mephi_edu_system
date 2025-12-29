package edu.edu_system.repository;

import edu.edu_system.entity.Quiz;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuizRepository extends JpaRepository<Quiz, Long> {
  Optional<Quiz> findByCourseModuleId(Long courseModuleId);
}
