package edu.edu_system.integration;

import static org.assertj.core.api.Assertions.assertThat;

import edu.edu_system.entity.Course;
import edu.edu_system.entity.CourseModule;
import edu.edu_system.entity.Lesson;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;

public class CourseContentTest extends BaseHttpTest {

  @Test
  void shouldCreateCourseAddModulesAndLessonsAndUpdateAndDeleteLesson() {
    Course course = createCourse("Java", "Basics", null, teacher.getId());

    CourseModule m1 = addModule(course.getId(), "Intro", 1);
    CourseModule m2 = addModule(course.getId(), "OOP", 2);

    Lesson l1 = createLesson(m1.getId(), "Variables", "content", 1);
    Lesson l2 = createLesson(m1.getId(), "If/Else", "content", 2);

    Course[] allCourses =
        restClient
            .get()
            .uri("/api/courses")
            .exchange()
            .expectStatus()
            .is2xxSuccessful()
            .expectBody(Course[].class)
            .returnResult()
            .getResponseBody();

    assertThat(allCourses).isNotNull();
    assertThat(Stream.of(allCourses).anyMatch(c -> c.getId().equals(course.getId()))).isTrue();

    CourseModule[] modules =
        restClient
            .get()
            .uri("/api/courses/{courseId}/modules", course.getId())
            .exchange()
            .expectStatus()
            .is2xxSuccessful()
            .expectBody(CourseModule[].class)
            .returnResult()
            .getResponseBody();

    assertThat(modules).isNotNull();
    assertThat(modules).extracting(CourseModule::getId).contains(m1.getId(), m2.getId());

    Lesson[] lessons =
        restClient
            .get()
            .uri("/api/lessons/module/{moduleId}", m1.getId())
            .exchange()
            .expectStatus()
            .is2xxSuccessful()
            .expectBody(Lesson[].class)
            .returnResult()
            .getResponseBody();

    assertThat(lessons).isNotNull();
    assertThat(lessons).extracting(Lesson::getId).contains(l1.getId(), l2.getId());

    Lesson updated =
        restClient
            .post()
            .uri(
                uriBuilder ->
                    uriBuilder
                        .path("/api/lessons/{id}/add")
                        .queryParam("title", "Variables v2")
                        .queryParam("content", "new")
                        .queryParam("orderIndex", 10)
                        .build(l1.getId()))
            .exchange()
            .expectStatus()
            .is2xxSuccessful()
            .expectBody(Lesson.class)
            .returnResult()
            .getResponseBody();

    assertThat(updated).isNotNull();
    assertThat(updated.getTitle()).isEqualTo("Variables v2");

    restClient
        .delete()
        .uri("/api/lessons/{id}", l2.getId())
        .exchange()
        .expectStatus()
        .is2xxSuccessful();

    Lesson[] lessonsAfterDelete =
        restClient
            .get()
            .uri("/api/lessons/module/{moduleId}", m1.getId())
            .exchange()
            .expectStatus()
            .is2xxSuccessful()
            .expectBody(Lesson[].class)
            .returnResult()
            .getResponseBody();

    assertThat(lessonsAfterDelete).isNotNull();
    assertThat(Stream.of(lessonsAfterDelete).anyMatch(x -> x.getId().equals(l2.getId()))).isFalse();
  }
}
