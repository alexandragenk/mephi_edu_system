package edu.edu_system.bootstrap;

import edu.edu_system.entity.*;
import edu.edu_system.repository.*;
import edu.edu_system.service.*;
import java.time.LocalDate;
import java.util.Map;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("test")
public class DataSeeder implements CommandLineRunner {
  private final UserRepository userRepository;
  private final CategoryRepository categoryRepository;
  private final CourseService courseService;
  private final EnrollmentService enrollmentService;
  private final AssignmentService assignmentService;
  private final QuizService quizService;
  private final TagRepository tagRepository;
  private final ProfileRepository profileRepository;
  private final CourseReviewRepository courseReviewRepository;
  private final LessonService lessonService;

  public DataSeeder(
      UserRepository userRepository,
      CategoryRepository categoryRepository,
      CourseService courseService,
      EnrollmentService enrollmentService,
      AssignmentService assignmentService,
      QuizService quizService,
      TagRepository tagRepository,
      ProfileRepository profileRepository,
      CourseReviewRepository courseReviewRepository,
      LessonService lessonService) {
    this.userRepository = userRepository;
    this.categoryRepository = categoryRepository;
    this.courseService = courseService;
    this.enrollmentService = enrollmentService;
    this.assignmentService = assignmentService;
    this.quizService = quizService;
    this.tagRepository = tagRepository;
    this.profileRepository = profileRepository;
    this.courseReviewRepository = courseReviewRepository;
    this.lessonService = lessonService;
  }

  @Override
  public void run(String... args) {
    if (userRepository.count() > 0) {
      return; // protect from re-seeding
    }
    seedData();
  }

  private void seedData() {

    // Users
    User teacher =
        userRepository.save(new User("Dr. John Smith", "john.smith@university.edu", "TEACHER"));
    User student1 = userRepository.save(new User("Alice Johnson", "alice@student.edu", "STUDENT"));
    User student2 = userRepository.save(new User("Bob Wilson", "bob@student.edu", "STUDENT"));

    // Profiles
    profileRepository.save(new UserProfile(teacher, "Senior Java Engineer", "teacher-avatar.jpg"));
    profileRepository.save(
        new UserProfile(student1, "Computer Science Student", "student-avatar.jpg"));

    // Categories
    Category programming = categoryRepository.save(new Category("Programming"));
    Category databases = categoryRepository.save(new Category("Databases"));

    // Tags
    Tag javaTag = tagRepository.save(new Tag("Java"));
    Tag springTag = tagRepository.save(new Tag("Spring"));
    Tag hibernateTag = tagRepository.save(new Tag("Hibernate"));

    // Courses
    Course javaCourse =
        courseService.createCourse(
            "Java Fundamentals",
            "Comprehensive introduction to Java programming",
            programming.getId(),
            teacher.getId());
    javaCourse.setStartDate(LocalDate.now().minusDays(30));

    Course hibernateCourse =
        courseService.createCourse(
            "Hibernate ORM Mastery",
            "Advanced Hibernate and JPA concepts",
            databases.getId(),
            teacher.getId());
    hibernateCourse.setStartDate(LocalDate.now().minusDays(15));

    // Course tags
    courseService.addTagToCourse(javaCourse.getId(), javaTag.getId());
    courseService.addTagToCourse(hibernateCourse.getId(), hibernateTag.getId());
    courseService.addTagToCourse(hibernateCourse.getId(), springTag.getId());

    // Modules
    CourseModule javaBasics = courseService.addModuleToCourse(javaCourse.getId(), "Java Basics", 1);
    CourseModule javaOop =
        courseService.addModuleToCourse(javaCourse.getId(), "Object-Oriented Programming", 2);

    CourseModule hibernateIntro =
        courseService.addModuleToCourse(hibernateCourse.getId(), "Introduction to Hibernate", 1);
    CourseModule jpaMappings =
        courseService.addModuleToCourse(hibernateCourse.getId(), "JPA Mappings", 2);

    // Lessons
    Lesson lesson1 =
        lessonService.createLesson(
            javaBasics.getId(),
            "Variables and Data Types",
            "Learn Java variables and primitive data types",
            0);

    // Enrollments
    enrollmentService.enrollStudent(javaCourse.getId(), student1.getId());
    enrollmentService.enrollStudent(javaCourse.getId(), student2.getId());
    enrollmentService.enrollStudent(hibernateCourse.getId(), student1.getId());

    // Assignments
    Assignment assignment =
        assignmentService.createAssignment(
            lesson1.getId(),
            "Implement Hello World",
            "Create a Java program that prints 'Hello World'",
            LocalDate.now().plusDays(7),
            100);

    Submission submission =
        assignmentService.submitAssignment(
            assignment.getId(),
            student1.getId(),
            """
                public class Main {
                    public static void main(String[] args) {
                        System.out.println("Hello World");
                    }
                }
                """);

    assignmentService.gradeSubmission(submission.getId(), 95, "Well done!");

    // Quiz
    Quiz quiz = quizService.createQuiz(hibernateIntro.getId(), "Hibernate Basics Quiz", 30);

    Question question =
        quizService.addQuestionToQuiz(quiz.getId(), "What does ORM stand for?", "SINGLE_CHOICE");

    quizService.addAnswerOption(question.getId(), "Object-Relational Mapping", true);
    quizService.addAnswerOption(question.getId(), "Object-Relative Model", false);
    quizService.addAnswerOption(question.getId(), "Online Resource Manager", false);
    quizService.takeQuiz(quiz.getId(), student1.getId(), Map.of(1L, 1L));

    // Reviews
    courseReviewRepository.save(new CourseReview(javaCourse, student1, 5, "Excellent course!"));
    courseReviewRepository.save(
        new CourseReview(
            hibernateCourse,
            student1,
            4,
            "Great course, but more practical examples would be helpful."));
  }
}
