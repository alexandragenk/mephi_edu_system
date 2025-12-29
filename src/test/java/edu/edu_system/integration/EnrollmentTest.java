package edu.edu_system.integration;

import static org.assertj.core.api.Assertions.assertThat;

import edu.edu_system.entity.Course;
import edu.edu_system.entity.Enrollment;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;

public class EnrollmentTest extends BaseHttpTest {

  @Test
  void shouldEnrollUnenrollAndList() {
    Course course = createCourse("DB", "SQL", null, teacher.getId());

    Enrollment e =
        restClient
            .post()
            .uri(
                uriBuilder ->
                    uriBuilder
                        .path("/api/enrollments")
                        .queryParam("courseId", course.getId())
                        .queryParam("studentId", student.getId())
                        .build())
            .exchange()
            .expectStatus()
            .is2xxSuccessful()
            .expectBody(Enrollment.class)
            .returnResult()
            .getResponseBody();

    assertThat(e).isNotNull();

    Boolean check =
        restClient
            .get()
            .uri(
                uriBuilder ->
                    uriBuilder
                        .path("/api/enrollments/check")
                        .queryParam("courseId", course.getId())
                        .queryParam("studentId", student.getId())
                        .build())
            .exchange()
            .expectStatus()
            .is2xxSuccessful()
            .expectBody(Boolean.class)
            .returnResult()
            .getResponseBody();

    assertThat(check).isTrue();

    Enrollment[] byStudent =
        restClient
            .get()
            .uri("/api/enrollments/student/{studentId}", student.getId())
            .exchange()
            .expectStatus()
            .is2xxSuccessful()
            .expectBody(Enrollment[].class)
            .returnResult()
            .getResponseBody();

    assertThat(byStudent).isNotNull();
    assertThat(byStudent).isNotEmpty();

    Enrollment[] byCourse =
        restClient
            .get()
            .uri("/api/enrollments/course/{courseId}", course.getId())
            .exchange()
            .expectStatus()
            .is2xxSuccessful()
            .expectBody(Enrollment[].class)
            .returnResult()
            .getResponseBody();

    assertThat(byCourse).isNotNull();
    assertThat(byCourse).isNotEmpty();

    Course[] courses =
        restClient
            .get()
            .uri("/api/enrollments/student/{studentId}/courses", student.getId())
            .exchange()
            .expectStatus()
            .is2xxSuccessful()
            .expectBody(Course[].class)
            .returnResult()
            .getResponseBody();

    assertThat(courses).isNotNull();
    assertThat(Stream.of(courses).anyMatch(c -> c.getId().equals(course.getId()))).isTrue();

    restClient
        .delete()
        .uri(
            uriBuilder ->
                uriBuilder
                    .path("/api/enrollments")
                    .queryParam("courseId", course.getId())
                    .queryParam("studentId", student.getId())
                    .build())
        .exchange()
        .expectStatus()
        .is2xxSuccessful();

    Boolean checkAfter =
        restClient
            .get()
            .uri(
                uriBuilder ->
                    uriBuilder
                        .path("/api/enrollments/check")
                        .queryParam("courseId", course.getId())
                        .queryParam("studentId", student.getId())
                        .build())
            .exchange()
            .expectStatus()
            .is2xxSuccessful()
            .expectBody(Boolean.class)
            .returnResult()
            .getResponseBody();

    assertThat(checkAfter).isFalse();
  }
}
