package edu.edu_system.integration;

import static org.assertj.core.api.Assertions.assertThat;

import edu.edu_system.entity.*;
import java.time.LocalDate;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;

public class AssignmentTest extends BaseHttpTest {

  @Test
  void shouldCreateAssignmentSubmitGradeAndList() {
    Course course = createCourse("Algo", "LT", null, teacher.getId());
    CourseModule module = addModule(course.getId(), "M1", 1);
    Lesson lesson = createLesson(module.getId(), "L1", "c", 1);

    Assignment assignment =
        createAssignment(lesson.getId(), "HW1", "do it", LocalDate.now().plusDays(7), 100);

    Assignment[] byLesson =
        restClient
            .get()
            .uri("/api/assignments/lesson/{lessonId}", lesson.getId())
            .exchange()
            .expectStatus()
            .is2xxSuccessful()
            .expectBody(Assignment[].class)
            .returnResult()
            .getResponseBody();

    assertThat(byLesson).isNotNull();
    assertThat(Stream.of(byLesson).anyMatch(a -> a.getId().equals(assignment.getId()))).isTrue();

    Assignment[] byCourse =
        restClient
            .get()
            .uri("/api/assignments/course/{courseId}", course.getId())
            .exchange()
            .expectStatus()
            .is2xxSuccessful()
            .expectBody(Assignment[].class)
            .returnResult()
            .getResponseBody();

    assertThat(byCourse).isNotNull();
    assertThat(Stream.of(byLesson).anyMatch(a -> a.getId().equals(assignment.getId()))).isTrue();

    Submission submission = submitAssignment(assignment.getId(), student.getId(), "my work");
    gradeSubmission(submission.getId(), 95, "ok");

    Assignment[] byAssignment =
        restClient
            .get()
            .uri("/api/assignments/{assignmentId}/submissions", assignment.getId())
            .exchange()
            .expectStatus()
            .is2xxSuccessful()
            .expectBody(Assignment[].class)
            .returnResult()
            .getResponseBody();

    assertThat(byAssignment).isNotNull();
    assertThat(Stream.of(byLesson).anyMatch(s -> s.getId().equals(submission.getId()))).isTrue();

    Assignment[] byStudent =
        restClient
            .get()
            .uri("/api/assignments/submissions/student/{studentId}", student.getId())
            .exchange()
            .expectStatus()
            .is2xxSuccessful()
            .expectBody(Assignment[].class)
            .returnResult()
            .getResponseBody();

    assertThat(byStudent).isNotNull();
    assertThat(Stream.of(byLesson).anyMatch(s -> s.getId().equals(submission.getId()))).isTrue();
  }
}
