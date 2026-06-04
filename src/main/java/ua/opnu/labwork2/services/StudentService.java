package ua.opnu.labwork2.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.opnu.labwork2.dto.CourseResponse;
import ua.opnu.labwork2.dto.StudentCreateRequest;
import ua.opnu.labwork2.dto.StudentResponse;
import ua.opnu.labwork2.dto.StudentUpdateRequest;
import ua.opnu.labwork2.entities.Course;
import ua.opnu.labwork2.entities.Student;
import ua.opnu.labwork2.exceptions.DuplicateResourceException;
import ua.opnu.labwork2.exceptions.ResourceNotFoundException;
import ua.opnu.labwork2.repositories.StudentRepository;

import java.util.List;
import java.util.Set;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<StudentResponse> getAll() {
        return studentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public StudentResponse getById(Long id) {
        Student student = studentRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found"));

        return mapToResponse(student);
    }

    public StudentResponse create(StudentCreateRequest request) {

        // Перевірка емейлу
        if (studentRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException(
                    "Student email already exists");
        }

        Student student = new Student();

        student.setFirstName(request.firstName());
        student.setLastName(request.lastName());
        student.setEmail(request.email());
        student.setRegistrationDate(request.registrationDate());

        Student savedStudent = studentRepository.save(student);

        return mapToResponse(savedStudent);
    }

    public StudentResponse update(Long id, StudentUpdateRequest request) {

        Student student = studentRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found"));

        // Перевірка емейлу
        Student existing = studentRepository.findByEmail(request.email());

        if (existing != null && !existing.getId().equals(id)) {
            throw new DuplicateResourceException("Student email already exists");
        }

        student.setFirstName(request.firstName());
        student.setLastName(request.lastName());
        student.setEmail(request.email());
        student.setRegistrationDate(request.registrationDate());

        Student updatedStudent = studentRepository.save(student);

        return mapToResponse(updatedStudent);
    }

    public void delete(Long id) {
        studentRepository.deleteById(id);
    }

    public Set<CourseResponse>
    getStudentCourses(Long studentId) {

        Student student = studentRepository
                .findById(studentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found"));

        return student.getCourses()
                .stream()
                .map(this::mapCourseToResponse)
                .collect(java.util.stream.Collectors.toSet());
    }

    private StudentResponse mapToResponse(Student student) {

        return new StudentResponse(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getRegistrationDate()
        );
    }

    private CourseResponse mapCourseToResponse(Course course) {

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
