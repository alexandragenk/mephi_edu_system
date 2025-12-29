package edu.edu_system.service;

import edu.edu_system.entity.Course;
import edu.edu_system.entity.Enrollment;
import edu.edu_system.entity.User;
import edu.edu_system.repository.CourseRepository;
import edu.edu_system.repository.EnrollmentRepository;
import edu.edu_system.repository.UserRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class EnrollmentService {
  private final EnrollmentRepository enrollmentRepository;
  private final UserRepository userRepository;
  private final CourseRepository courseRepository;

  public EnrollmentService(
      EnrollmentRepository enrollmentRepository,
      UserRepository userRepository,
      CourseRepository courseRepository) {
    this.enrollmentRepository = enrollmentRepository;
    this.userRepository = userRepository;
    this.courseRepository = courseRepository;
  }

  public Enrollment enrollStudent(Long courseId, Long studentId) {
    if (enrollmentRepository.existsByStudentIdAndCourseId(studentId, courseId)) {
      throw new ResponseStatusException(
          HttpStatus.CONFLICT, "Student already enrolled to this course");
    }

    User student =
        userRepository
            .findById(studentId)
            .orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
    Course course =
        courseRepository
            .findById(courseId)
            .orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found"));

    Enrollment enrollment = new Enrollment(student, course, LocalDate.now(), "Active");
    return enrollmentRepository.save(enrollment);
  }

  public void unenrollStudent(Long courseId, Long studentId) {
    Enrollment enrollment =
        enrollmentRepository
            .findByStudentIdAndCourseId(studentId, courseId)
            .orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Record not found"));
    enrollmentRepository.delete(enrollment);
  }

  public List<Enrollment> getStudentEnrollments(Long studentId) {
    return enrollmentRepository.findByStudentId(studentId);
  }

  public List<Enrollment> getCourseEnrollments(Long courseId) {
    return enrollmentRepository.findByCourseId(courseId);
  }

  public List<Course> getStudentCourses(Long studentId) {
    List<Enrollment> enrollments = enrollmentRepository.findByStudentId(studentId);
    return enrollments.stream().map(Enrollment::getCourse).toList();
  }

  public boolean isStudentEnrolled(Long courseId, Long studentId) {
    return enrollmentRepository.existsByStudentIdAndCourseId(studentId, courseId);
  }
}
