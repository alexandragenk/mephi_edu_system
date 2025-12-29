package edu.edu_system.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "lessons")
public class Lesson {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotNull
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "module_id")
  @JsonIgnore
  private CourseModule courseModule;

  @NotBlank private String title;

  private String content;

  @OneToMany(
      mappedBy = "lesson",
      fetch = FetchType.LAZY,
      cascade = CascadeType.ALL,
      orphanRemoval = true)
  @JsonIgnore
  private List<Assignment> assignments = new ArrayList<>();

  @Column(name = "order_index")
  private Integer orderIndex;

  public Lesson() {}

  public Lesson(CourseModule courseModule, String title, String content, int orderIndex) {
    this.courseModule = courseModule;
    this.title = title;
    this.content = content;
    this.orderIndex = orderIndex;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public CourseModule getCourseModule() {
    return courseModule;
  }

  public void setCourseModule(CourseModule courseModule) {
    this.courseModule = courseModule;
  }

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public String getContent() {
    return content;
  }

  public void setContent(String content) {
    this.content = content;
  }

  public List<Assignment> getAssignments() {
    return assignments;
  }

  public void setAssignments(List<Assignment> assignments) {
    this.assignments = assignments;
  }

  public Integer getOrderIndex() {
    return orderIndex;
  }

  public void setOrderIndex(Integer orderIndex) {
    this.orderIndex = orderIndex;
  }
}
