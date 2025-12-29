package edu.edu_system.integration;

import static org.assertj.core.api.Assertions.assertThat;

import edu.edu_system.entity.*;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;

public class QuizTest extends BaseHttpTest {

  @Test
  void shouldCreateQuizAddQuestionsTakeAndListResults() {
    Course course = createCourse("Spring", "Q", null, teacher.getId());
    CourseModule module = addModule(course.getId(), "Module", 1);

    Quiz quiz = createQuiz(module.getId(), "Quiz1", 60);

    Question q1 = addQuestion(quiz.getId(), "2+2?", "SINGLE");
    AnswerOption o1 = addOption(q1.getId(), "3", false);
    AnswerOption o2 = addOption(q1.getId(), "4", true);

    Question q2 = addQuestion(quiz.getId(), "1+1?", "SINGLE");
    AnswerOption o3 = addOption(q2.getId(), "2", true);

    QuizSubmission sub =
        takeQuiz(
            quiz.getId(),
            student.getId(),
            Map.of(
                q1.getId(), o2.getId(),
                q2.getId(), o3.getId()));

    assertThat(sub).isNotNull();

    Quiz byModule =
        restClient
            .get()
            .uri("/api/quizzes/module/{moduleId}", module.getId())
            .exchange()
            .expectStatus()
            .is2xxSuccessful()
            .expectBody(Quiz.class)
            .returnResult()
            .getResponseBody();

    assertThat(byModule).isNotNull();
    assertThat(byModule.getId()).isEqualTo(quiz.getId());

    QuizSubmission[] byQuiz =
        restClient
            .get()
            .uri("/api/quizzes/{quizId}/submissions", quiz.getId())
            .exchange()
            .expectStatus()
            .is2xxSuccessful()
            .expectBody(QuizSubmission[].class)
            .returnResult()
            .getResponseBody();

    assertThat(byQuiz).isNotNull();
    assertThat(Stream.of(byQuiz).anyMatch(s -> s.getId().equals(sub.getId()))).isTrue();

    QuizSubmission[] byStudent =
        restClient
            .get()
            .uri("/api/quizzes/submissions/student/{studentId}", student.getId())
            .exchange()
            .expectStatus()
            .is2xxSuccessful()
            .expectBody(QuizSubmission[].class)
            .returnResult()
            .getResponseBody();

    assertThat(byStudent).isNotNull();
    assertThat(Stream.of(byStudent).anyMatch(s -> s.getId().equals(sub.getId()))).isTrue();
  }
}
