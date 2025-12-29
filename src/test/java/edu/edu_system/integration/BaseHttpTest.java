package edu.edu_system.integration;

import edu.edu_system.bootstrap.DataSeeder;
import edu.edu_system.entity.*;
import java.time.LocalDate;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.client.RestTestClient;

@AutoConfigureRestTestClient
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public abstract class BaseHttpTest {

  @Autowired protected RestTestClient restClient;

  @MockitoBean
  @SuppressWarnings("unused")
  private DataSeeder dataSeeder;

  protected User teacher;
  protected User student;

  @BeforeEach
  void baseSetUp() {
    teacher = registerUser("Teacher", uniqueEmail("teacher"), "TEACHER");
    student = registerUser("Student", uniqueEmail("student"), "STUDENT");
  }

  protected static String uniqueEmail(String prefix) {
    return prefix + "-" + System.nanoTime() + "@example.com";
  }

  protected User registerUser(String name, String email, String role) {
    return restClient
        .post()
        .uri(
            uriBuilder ->
                uriBuilder
                    .path("/api/users/register")
                    .queryParam("name", name)
                    .queryParam("email", email)
                    .queryParam("role", role)
                    .build())
        .exchange()
        .expectStatus()
        .is2xxSuccessful()
        .expectBody(User.class)
        .returnResult()
        .getResponseBody();
  }

  protected Course createCourse(String title, String description, Long categoryId, Long teacherId) {
    return restClient
        .post()
        .uri(
            uriBuilder -> {
              var b =
                  uriBuilder
                      .path("/api/courses")
                      .queryParam("title", title)
                      .queryParam("description", description)
                      .queryParam("teacherId", teacherId);
              if (categoryId != null) {
                b.queryParam("categoryId", categoryId);
              }
              return b.build();
            })
        .exchange()
        .expectStatus()
        .is2xxSuccessful()
        .expectBody(Course.class)
        .returnResult()
        .getResponseBody();
  }

  protected CourseModule addModule(long courseId, String title, Integer orderIndex) {
    return restClient
        .post()
        .uri(
            uriBuilder ->
                uriBuilder
                    .path("/api/courses/{courseId}/modules")
                    .queryParam("title", title)
                    .queryParam("orderIndex", orderIndex)
                    .build(courseId))
        .exchange()
        .expectStatus()
        .is2xxSuccessful()
        .expectBody(CourseModule.class)
        .returnResult()
        .getResponseBody();
  }

  protected Lesson createLesson(long moduleId, String title, String content, int orderIndex) {
    return restClient
        .post()
        .uri(
            uriBuilder ->
                uriBuilder
                    .path("/api/lessons")
                    .queryParam("moduleId", moduleId)
                    .queryParam("title", title)
                    .queryParam("content", content)
                    .queryParam("orderIndex", orderIndex)
                    .build())
        .exchange()
        .expectStatus()
        .is2xxSuccessful()
        .expectBody(Lesson.class)
        .returnResult()
        .getResponseBody();
  }

  protected Assignment createAssignment(
      long lessonId, String title, String description, LocalDate dueDate, int maxScore) {
    return restClient
        .post()
        .uri(
            uriBuilder ->
                uriBuilder
                    .path("/api/assignments")
                    .queryParam("lessonId", lessonId)
                    .queryParam("title", title)
                    .queryParam("description", description)
                    .queryParam("dueDate", dueDate.toString())
                    .queryParam("maxScore", maxScore)
                    .build())
        .exchange()
        .expectStatus()
        .is2xxSuccessful()
        .expectBody(Assignment.class)
        .returnResult()
        .getResponseBody();
  }

  protected Submission submitAssignment(long assignmentId, long studentId, String content) {
    return restClient
        .post()
        .uri(
            uriBuilder ->
                uriBuilder
                    .path("/api/assignments/{assignmentId}/submit")
                    .queryParam("studentId", studentId)
                    .queryParam("content", content)
                    .build(assignmentId))
        .exchange()
        .expectStatus()
        .is2xxSuccessful()
        .expectBody(Submission.class)
        .returnResult()
        .getResponseBody();
  }

  protected void gradeSubmission(long submissionId, int score, String feedback) {
    restClient
        .put()
        .uri(
            uriBuilder ->
                uriBuilder
                    .path("/api/assignments/submissions/{submissionId}/grade")
                    .queryParam("score", score)
                    .queryParam("feedback", feedback)
                    .build(submissionId))
        .exchange()
        .expectStatus()
        .is2xxSuccessful();
  }

  protected Quiz createQuiz(long moduleId, String title, Integer timeLimit) {
    var b =
        restClient
            .post()
            .uri(
                uriBuilder -> {
                  var ub =
                      uriBuilder
                          .path("/api/quizzes")
                          .queryParam("courseModuleId", moduleId)
                          .queryParam("title", title);
                  if (timeLimit != null) {
                    ub.queryParam("timeLimit", timeLimit);
                  }
                  return ub.build();
                });
    return b.exchange()
        .expectStatus()
        .is2xxSuccessful()
        .expectBody(Quiz.class)
        .returnResult()
        .getResponseBody();
  }

  protected Question addQuestion(long quizId, String text, String type) {
    return restClient
        .post()
        .uri(
            uriBuilder ->
                uriBuilder
                    .path("/api/quizzes/{quizId}/questions")
                    .queryParam("text", text)
                    .queryParam("type", type)
                    .build(quizId))
        .exchange()
        .expectStatus()
        .is2xxSuccessful()
        .expectBody(Question.class)
        .returnResult()
        .getResponseBody();
  }

  protected AnswerOption addOption(long questionId, String text, boolean isCorrect) {
    return restClient
        .post()
        .uri(
            uriBuilder ->
                uriBuilder
                    .path("/api/quizzes/questions/{questionId}/options")
                    .queryParam("text", text)
                    .queryParam("isCorrect", isCorrect)
                    .build(questionId))
        .exchange()
        .expectStatus()
        .is2xxSuccessful()
        .expectBody(AnswerOption.class)
        .returnResult()
        .getResponseBody();
  }

  protected QuizSubmission takeQuiz(long quizId, long studentId, Map<Long, Long> answers) {
    return restClient
        .post()
        .uri(
            uriBuilder ->
                uriBuilder
                    .path("/api/quizzes/{quizId}/take")
                    .queryParam("studentId", studentId)
                    .build(quizId))
        .contentType(MediaType.APPLICATION_JSON)
        .body(answers)
        .exchange()
        .expectStatus()
        .is2xxSuccessful()
        .expectBody(QuizSubmission.class)
        .returnResult()
        .getResponseBody();
  }
}
