package edu.edu_system.service;

import edu.edu_system.entity.*;
import edu.edu_system.repository.*;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class QuizService {
  private final QuizRepository quizRepository;
  private final QuestionRepository questionRepository;
  private final AnswerOptionRepository answerOptionRepository;
  private final QuizSubmissionRepository quizSubmissionRepository;
  private final UserRepository userRepository;
  private final ModuleRepository moduleRepository;

  public QuizService(
      QuizRepository quizRepository,
      QuestionRepository questionRepository,
      AnswerOptionRepository answerOptionRepository,
      QuizSubmissionRepository quizSubmissionRepository,
      UserRepository userRepository,
      ModuleRepository moduleRepository) {
    this.quizRepository = quizRepository;
    this.questionRepository = questionRepository;
    this.answerOptionRepository = answerOptionRepository;
    this.quizSubmissionRepository = quizSubmissionRepository;
    this.userRepository = userRepository;
    this.moduleRepository = moduleRepository;
  }

  public Quiz createQuiz(Long courseModuleId, String title, Integer timeLimit) {
    CourseModule courseModule =
        moduleRepository
            .findById(courseModuleId)
            .orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Module not found"));

    Quiz quiz = new Quiz(courseModule, title);
    quiz.setTimeLimit(timeLimit);
    return quizRepository.save(quiz);
  }

  public Question addQuestionToQuiz(Long quizId, String text, String type) {
    Quiz quiz =
        quizRepository
            .findById(quizId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Quiz not found"));

    return questionRepository.save(new Question(quiz, text, type));
  }

  public AnswerOption addAnswerOption(Long questionId, String text, boolean isCorrect) {
    Question question =
        questionRepository
            .findById(questionId)
            .orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Question not found"));

    return answerOptionRepository.save(new AnswerOption(question, text, isCorrect));
  }

  public QuizSubmission takeQuiz(Long quizId, Long studentId, Map<Long, Long> answers) {
    if (quizSubmissionRepository.existsByQuizIdAndStudentId(quizId, studentId)) {
      throw new ResponseStatusException(
          HttpStatus.CONFLICT, "Student has already completed this quiz");
    }

    Quiz quiz =
        quizRepository
            .findById(quizId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Quiz not found"));
    User student =
        userRepository
            .findById(studentId)
            .orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));

    int correctAnswers = 0;
    for (Question question : quiz.getQuestions()) {
      Long selectedOptionId = answers.get(question.getId());
      if (selectedOptionId != null) {
        AnswerOption selectedOption =
            answerOptionRepository
                .findById(selectedOptionId)
                .orElseThrow(
                    () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Answer not found"));
        if (selectedOption.isCorrect()) {
          correctAnswers++;
        }
      }
    }

    int score =
        !quiz.getQuestions().isEmpty() ? (correctAnswers * 100) / quiz.getQuestions().size() : 0;

    QuizSubmission submission = new QuizSubmission(quiz, student, score);
    return quizSubmissionRepository.save(submission);
  }

  public List<QuizSubmission> getQuizSubmissions(Long quizId) {
    return quizSubmissionRepository.findByQuizId(quizId);
  }

  public List<QuizSubmission> getStudentQuizSubmissions(Long studentId) {
    return quizSubmissionRepository.findByStudentId(studentId);
  }

  public Quiz getQuizByModuleId(Long courseModuleId) {
    return quizRepository
        .findByCourseModuleId(courseModuleId)
        .orElseThrow(
            () ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Test not found for this module"));
  }
}
