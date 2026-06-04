package ua.opnu.labwork2.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.opnu.labwork2.dto.CourseResponse;
import ua.opnu.labwork2.dto.InstructorCreateRequest;
import ua.opnu.labwork2.dto.InstructorResponse;
import ua.opnu.labwork2.dto.InstructorUpdateRequest;
import ua.opnu.labwork2.entities.Course;
import ua.opnu.labwork2.entities.Instructor;
import ua.opnu.labwork2.exceptions.DuplicateResourceException;
import ua.opnu.labwork2.exceptions.ResourceNotFoundException;
import ua.opnu.labwork2.repositories.InstructorRepository;

import java.util.List;

@Service
public class InstructorService {

    private final InstructorRepository instructorRepository;

    @Autowired
    public InstructorService(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }

    public List<InstructorResponse> getAll() {
        return instructorRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    public InstructorResponse getById(Long id) {
        Instructor instructor = instructorRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Instructor not found"));
        return mapToResponse(instructor);
    }

    public InstructorResponse create(InstructorCreateRequest request) {

        // Перевірка емейлу
        if (instructorRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Instructor email already exists");
        }

        Instructor instructor = new Instructor();

        instructor.setFirstName(request.firstName());
        instructor.setLastName(request.lastName());
        instructor.setEmail(request.email());
        instructor.setSpecialisation(request.specialisation());

        Instructor savedInstructor = instructorRepository.save(instructor);

        return mapToResponse(savedInstructor);
    }

    public InstructorResponse update(Long id, InstructorUpdateRequest request) {

        Instructor instructor = instructorRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Instructor not found"));

        // Перевірка емейлу
        Instructor existing = instructorRepository.findByEmail(request.email());

        if (existing != null && !existing.getId().equals(id)) {
            throw new DuplicateResourceException(
                    "Instructor email already exists");
        }

        instructor.setFirstName(request.firstName());
        instructor.setLastName(request.lastName());
        instructor.setEmail(request.email());
        instructor.setSpecialisation(request.specialisation());
        Instructor updatedInstructor = instructorRepository.save(instructor);

        return mapToResponse(updatedInstructor);
    }

    public void delete(Long id) {
        instructorRepository.deleteById(id);
    }

    private InstructorResponse mapToResponse(Instructor instructor) {

        return new InstructorResponse(
                instructor.getId(),
                instructor.getFirstName(),
                instructor.getLastName(),
                instructor.getEmail(),
                instructor.getSpecialisation()
        );
    }

    public List<CourseResponse>
    getInstructorCourses(Long instructorId) {

        Instructor instructor = instructorRepository
                .findById(instructorId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Instructor not found"));

        return instructor.getCourses()
                .stream()
                .map(this::mapCourseToResponse)
                .toList();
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
