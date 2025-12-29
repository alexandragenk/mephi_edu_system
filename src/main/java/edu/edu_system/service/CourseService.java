package edu.edu_system.service;

import edu.edu_system.entity.*;
import edu.edu_system.repository.*;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class CourseService {
  private final CourseRepository courseRepository;
  private final CategoryRepository categoryRepository;
  private final UserRepository userRepository;
  private final ModuleRepository courseModuleRepository;
  private final TagRepository tagRepository;

  public CourseService(
      CourseRepository courseRepository,
      CategoryRepository categoryRepository,
      UserRepository userRepository,
      ModuleRepository courseModuleRepository,
      TagRepository tagRepository) {
    this.courseRepository = courseRepository;
    this.categoryRepository = categoryRepository;
    this.userRepository = userRepository;
    this.courseModuleRepository = courseModuleRepository;
    this.tagRepository = tagRepository;
  }

  public Course createCourse(String title, String description, Long categoryId, Long teacherId) {
    Category category =
        categoryId != null
            ? categoryRepository
                .findById(categoryId)
                .orElseThrow(
                    () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found"))
            : null;
    User teacher =
        userRepository
            .findById(teacherId)
            .orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Teacher not found"));

    Course course = new Course(title, description, category, teacher);
    return courseRepository.save(course);
  }

  public Course getCourseById(Long courseId) {
    return courseRepository
        .findById(courseId)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found"));
  }

  public List<Course> getAllCourses() {
    return courseRepository.findAll();
  }

  public List<Course> getCoursesByCategory(Long categoryId) {
    return courseRepository.findByCategoryId(categoryId);
  }

  public List<Course> getCoursesByTeacher(Long teacherId) {
    return courseRepository.findByTeacherId(teacherId);
  }

  public Course updateCourse(Long courseId, String title, String description, Long teacherId) {
    User teacher =
        userRepository
            .findById(teacherId)
            .orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Teacher not found"));
    Course course = getCourseById(courseId);
    course.setTitle(title);
    course.setDescription(description);
    course.setTeacher(teacher);
    return courseRepository.save(course);
  }

  public void deleteCourse(Long courseId) {
    Course course = getCourseById(courseId);
    courseRepository.delete(course);
  }

  public CourseModule addModuleToCourse(Long courseId, String title, Integer orderIndex) {
    Course course = getCourseById(courseId);
    CourseModule courseModule = new CourseModule(course, title, orderIndex);
    return courseModuleRepository.save(courseModule);
  }

  public List<CourseModule> getCourseModules(Long courseId) {
    return courseModuleRepository.findByCourseIdOrderByOrderIndex(courseId);
  }

  public void addTagToCourse(Long courseId, Long tagId) {
    Course course = getCourseById(courseId);
    Tag tag =
        tagRepository
            .findById(tagId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tag not found"));
    course.getTags().add(tag);
    courseRepository.save(course);
  }
}
