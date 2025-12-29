package edu.edu_system.controller;

import edu.edu_system.entity.AnswerOption;
import edu.edu_system.entity.Question;
import edu.edu_system.entity.Quiz;
import edu.edu_system.entity.QuizSubmission;
import edu.edu_system.service.QuizService;
import java.util.List;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/quizzes")
public class QuizController {
  private final QuizService quizService;

  public QuizController(QuizService quizService) {
    this.quizService = quizService;
  }

  @PostMapping
  public ResponseEntity<Quiz> createQuiz(
      @RequestParam Long courseModuleId,
      @RequestParam String title,
      @RequestParam(required = false) Integer timeLimit) {
    return ResponseEntity.ok(quizService.createQuiz(courseModuleId, title, timeLimit));
  }

  @PostMapping("/{quizId}/questions")
  public ResponseEntity<Question> addQuestion(
      @PathVariable Long quizId, @RequestParam String text, @RequestParam String type) {
    return ResponseEntity.ok(quizService.addQuestionToQuiz(quizId, text, type));
  }

  @PostMapping("/questions/{questionId}/options")
  public ResponseEntity<AnswerOption> addAnswerOption(
      @PathVariable Long questionId, @RequestParam String text, @RequestParam boolean isCorrect) {
    return ResponseEntity.ok(quizService.addAnswerOption(questionId, text, isCorrect));
  }

  @PostMapping("/{quizId}/take")
  public ResponseEntity<QuizSubmission> takeQuiz(
      @PathVariable Long quizId,
      @RequestParam Long studentId,
      @RequestBody Map<Long, Long> answers) {
    return ResponseEntity.ok(quizService.takeQuiz(quizId, studentId, answers));
  }

  @GetMapping("/module/{courseModuleId}")
  public ResponseEntity<Quiz> getQuizByModule(@PathVariable Long courseModuleId) {
    return ResponseEntity.ok(quizService.getQuizByModuleId(courseModuleId));
  }

  @GetMapping("/{quizId}/submissions")
  public ResponseEntity<List<QuizSubmission>> getQuizSubmissions(@PathVariable Long quizId) {
    return ResponseEntity.ok(quizService.getQuizSubmissions(quizId));
  }

  @GetMapping("/submissions/student/{studentId}")
  public ResponseEntity<List<QuizSubmission>> getStudentQuizSubmissions(
      @PathVariable Long studentId) {
    return ResponseEntity.ok(quizService.getStudentQuizSubmissions(studentId));
  }
}
