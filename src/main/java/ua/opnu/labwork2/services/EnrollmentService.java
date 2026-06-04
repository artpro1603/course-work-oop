package ua.opnu.labwork2.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.opnu.labwork2.dto.EnrollmentCreateRequest;
import ua.opnu.labwork2.dto.EnrollmentProgressUpdateRequest;
import ua.opnu.labwork2.dto.EnrollmentResponse;
import ua.opnu.labwork2.entities.Course;
import ua.opnu.labwork2.entities.Enrollment;
import ua.opnu.labwork2.entities.Student;
import ua.opnu.labwork2.exceptions.BadRequestException;
import ua.opnu.labwork2.exceptions.CourseEnrollmentException;
import ua.opnu.labwork2.exceptions.ResourceNotFoundException;
import ua.opnu.labwork2.repositories.CourseRepository;
import ua.opnu.labwork2.repositories.EnrollmentRepository;
import ua.opnu.labwork2.repositories.StudentRepository;

import java.util.List;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    @Autowired
    public EnrollmentService(EnrollmentRepository enrollmentRepository, StudentRepository studentRepository, CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public List<EnrollmentResponse> getAll() {
        return enrollmentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public EnrollmentResponse getById(Long id) {
        Enrollment enrollment = enrollmentRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Enrollment not found"));

        return mapToResponse(enrollment);
    }

    public EnrollmentResponse create(EnrollmentCreateRequest request) {

        // Перевірка дати закінчення курсу, щоб вона не була раніше ніж дата початку
        if (request.completionDate() != null &&
                request.completionDate().isBefore(request.enrollmentDate())) {

            throw new BadRequestException("Completion date cannot be before enrollment date");
        }

        Student student = studentRepository
                        .findById(request.studentId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Student not found"));

        Course course = courseRepository
                        .findById(request.courseId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Course not found"));

        // Перевірка чи не був вже зарахований даний студент
        boolean exists = enrollmentRepository
                        .existsByStudentIdAndCourseId(request.studentId(), request.courseId());
        if (exists) {
            throw new CourseEnrollmentException("Student is already enrolled");
        }

        Enrollment enrollment = new Enrollment();

        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setEnrollmentDate(request.enrollmentDate());
        enrollment.setCompletionDate(request.completionDate());
        enrollment.setProgress(request.progress());

        Enrollment savedEnrollment = enrollmentRepository.save(enrollment);

        return mapToResponse(savedEnrollment);
    }

    public EnrollmentResponse updateProgress(Long id, EnrollmentProgressUpdateRequest request) {

        Enrollment enrollment = enrollmentRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Enrollment not found"));

        enrollment.setProgress(request.progress());

        Enrollment updatedEnrollment = enrollmentRepository.save(enrollment);

        return mapToResponse(updatedEnrollment);
    }

    public void delete(Long id) {
        enrollmentRepository.deleteById(id);
    }

    private EnrollmentResponse mapToResponse(Enrollment enrollment) {

        return new EnrollmentResponse(
                enrollment.getId(),
                enrollment.getStudent().getId(),
                enrollment.getCourse().getId(),
                enrollment.getEnrollmentDate(),
                enrollment.getCompletionDate(),
                enrollment.getProgress()
        );
    }
}
