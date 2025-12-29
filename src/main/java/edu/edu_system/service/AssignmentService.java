package edu.edu_system.service;

import edu.edu_system.entity.Assignment;
import edu.edu_system.entity.Lesson;
import edu.edu_system.entity.Submission;
import edu.edu_system.entity.User;
import edu.edu_system.repository.AssignmentRepository;
import edu.edu_system.repository.LessonRepository;
import edu.edu_system.repository.SubmissionRepository;
import edu.edu_system.repository.UserRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class AssignmentService {
  private final AssignmentRepository assignmentRepository;
  private final LessonRepository lessonRepository;
  private final SubmissionRepository submissionRepository;
  private final UserRepository userRepository;

  public AssignmentService(
      AssignmentRepository assignmentRepository,
      LessonRepository lessonRepository,
      SubmissionRepository submissionRepository,
      UserRepository userRepository) {
    this.assignmentRepository = assignmentRepository;
    this.lessonRepository = lessonRepository;
    this.submissionRepository = submissionRepository;
    this.userRepository = userRepository;
  }

  public Assignment createAssignment(
      Long lessonId, String title, String description, LocalDate dueDate, Integer maxScore) {
    Lesson lesson =
        lessonRepository
            .findById(lessonId)
            .orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Lesson not found"));

    return assignmentRepository.save(new Assignment(lesson, title, description, dueDate, maxScore));
  }

  public Assignment getAssignmentById(Long assignmentId) {
    return assignmentRepository
        .findById(assignmentId)
        .orElseThrow(
            () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Assignment not found"));
  }

  public List<Assignment> getAssignmentsByLesson(Long lessonId) {
    return assignmentRepository.findByLessonId(lessonId);
  }

  public List<Assignment> getAssignmentsByCourse(Long courseId) {
    return assignmentRepository.findByCourseId(courseId);
  }

  public Submission submitAssignment(Long assignmentId, Long studentId, String content) {
    if (submissionRepository.existsByAssignmentIdAndStudentId(assignmentId, studentId)) {
      throw new ResponseStatusException(HttpStatus.CONFLICT, "Student has already submitted");
    }

    Assignment assignment = getAssignmentById(assignmentId);
    User student =
        userRepository
            .findById(studentId)
            .orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));

    Submission submission = new Submission(assignment, student, content);
    return submissionRepository.save(submission);
  }

  public void gradeSubmission(Long submissionId, Integer score, String feedback) {
    Submission submission =
        submissionRepository
            .findById(submissionId)
            .orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Submission not found"));
    submission.setScore(score);
    submission.setFeedback(feedback);
    submissionRepository.save(submission);
  }

  public List<Submission> getSubmissionsByAssignment(Long assignmentId) {
    return submissionRepository.findByAssignmentId(assignmentId);
  }

  public List<Submission> getSubmissionsByStudent(Long studentId) {
    return submissionRepository.findByStudentId(studentId);
  }
}
