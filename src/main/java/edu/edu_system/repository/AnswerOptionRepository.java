package edu.edu_system.repository;

import edu.edu_system.entity.AnswerOption;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AnswerOptionRepository extends JpaRepository<AnswerOption, Long> {
  List<AnswerOption> findByQuestionId(Long questionId);
}
