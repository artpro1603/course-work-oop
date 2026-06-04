package ua.opnu.labwork2.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.opnu.labwork2.dto.*;
import ua.opnu.labwork2.entities.Course;
import ua.opnu.labwork2.entities.Instructor;
import ua.opnu.labwork2.exceptions.ResourceNotFoundException;
import ua.opnu.labwork2.repositories.CourseRepository;
import ua.opnu.labwork2.repositories.InstructorRepository;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;

    @Autowired
    public CourseService(CourseRepository courseRepository, InstructorRepository instructorRepository) {
        this.courseRepository = courseRepository;
        this.instructorRepository = instructorRepository;
    }

    public List<CourseResponse> getAll() {
        return courseRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public CourseResponse getById(Long id) {
        Course course = courseRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Course not found"));

        return mapToResponse(course);
    }

    public CourseResponse create(CourseCreateRequest request) {

        Course course = new Course();

        course.setTitle(request.title());
        course.setDescription(request.description());
        course.setLevel(request.level());
        course.setCreatedDate(request.createdDate());

        Instructor instructor = instructorRepository
                        .findById(request.instructorId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Instructor not found"));

        course.setInstructor(instructor);

        Course savedCourse = courseRepository.save(course);

        return mapToResponse(savedCourse);
    }

    public CourseResponse update(Long id,
            CourseUpdateRequest request) {

        Course course = courseRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Course not found"));

        course.setTitle(request.title());
        course.setDescription(request.description());
        course.setLevel(request.level());
        course.setCreatedDate(request.createdDate());

        Instructor instructor = instructorRepository
                .findById(request.instructorId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Instructor not found"));

        course.setInstructor(instructor);

        Course updatedCourse = courseRepository.save(course);

        return mapToResponse(updatedCourse);
    }

    public void delete(Long id) {
        courseRepository.deleteById(id);
    }

    public List<CourseResponse> getByInstructor(Long instructorId) {
        return courseRepository
                .findByInstructorId(instructorId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<ModuleResponse> getCourseModules(Long courseId) {

        Course course = courseRepository
                .findById(courseId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Course not found"));

        return course.getModules()
                .stream()
                .map(module -> new ModuleResponse(
                        module.getId(),
                        module.getTitle(),
                        module.getDescription(),
                        module.getOrderIndex(),
                        courseId
                ))
                .toList();
    }

    public Set<StudentResponse> getCourseStudents(Long courseId) {

        Course course = courseRepository
                .findById(courseId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Course not found"));

        return course.getStudents()
                .stream()
                .map(student -> new StudentResponse(
                        student.getId(),
                        student.getFirstName(),
                        student.getLastName(),
                        student.getEmail(),
                        student.getRegistrationDate()
                ))
                .collect(Collectors.toSet());
    }

    private CourseResponse mapToResponse(Course course) {

        return new CourseResponse(
                course.getId(),
                course.getTitle(),
                course.getDescription(),
                course.getLevel(),
                course.getCreatedDate(),
                course.getInstructor() != null
                        ? course.getInstructor().getId()
                        : null
        );
    }
}
