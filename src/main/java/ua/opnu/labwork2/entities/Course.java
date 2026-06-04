package ua.opnu.labwork2.entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String level;
    private LocalDate createdDate;


    @ManyToOne
    @JoinColumn(name = "instructor_id")
    private Instructor instructor;

    @OneToMany(mappedBy = "course")
    private List<Module> modules;

    @ManyToMany(mappedBy = "courses")
    private Set<Student> students = new HashSet<>();

    @OneToMany(mappedBy = "course")
    private List<Enrollment> enrollments;


    public Course() {
    }

    public Course(Long id, String title, String description, String level, LocalDate createdDate) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.level = level;
        this.createdDate = createdDate;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    public Set<Student> getStudents() {
        return students;
    }

    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }

    public void setModules(List<Module> modules) {
        this.modules = modules;
    }

    public void setStudents(Set<Student> students) {
        this.students = students;
    }

    public void setEnrollments(List<Enrollment> enrollments) {
        this.enrollments = enrollments;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getLevel() {
        return level;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public List<Module> getModules() {
        return modules;
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }
}
