package edu.edu_system.repository;

import edu.edu_system.entity.QuizSubmission;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuizSubmissionRepository extends JpaRepository<QuizSubmission, Long> {
  List<QuizSubmission> findByQuizId(Long quizId);

  List<QuizSubmission> findByStudentId(Long studentId);

  Optional<QuizSubmission> findByQuizIdAndStudentId(Long quizId, Long studentId);

  boolean existsByQuizIdAndStudentId(Long quizId, Long studentId);
}
