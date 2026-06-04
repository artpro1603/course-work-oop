package ua.opnu.labwork2.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.opnu.labwork2.dto.ModuleCreateRequest;
import ua.opnu.labwork2.dto.ModuleResponse;
import ua.opnu.labwork2.dto.ModuleUpdateRequest;
import ua.opnu.labwork2.entities.Course;
import ua.opnu.labwork2.entities.Module;
import ua.opnu.labwork2.exceptions.ModuleOrderException;
import ua.opnu.labwork2.exceptions.ResourceNotFoundException;
import ua.opnu.labwork2.repositories.CourseRepository;
import ua.opnu.labwork2.repositories.ModuleRepository;

import java.util.List;

@Service
public class ModuleService {

    private final ModuleRepository moduleRepository;
    private final CourseRepository courseRepository;

    @Autowired
    public ModuleService(ModuleRepository moduleRepository, CourseRepository courseRepository) {
        this.moduleRepository = moduleRepository;
        this.courseRepository = courseRepository;
    }

    public List<ModuleResponse> getAll() {
        return moduleRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public ModuleResponse getById(Long id) {
        Module module = moduleRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Module not found"));

        return mapToResponse(module);
    }

    public ModuleResponse create(ModuleCreateRequest request) {

        Course course = courseRepository
                .findById(request.courseId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Course not found"));

        // Перевірка чи вже існує модуль з таким індексом
        boolean exists = moduleRepository
                .existsByCourseIdAndOrderIndex(request.courseId(), request.orderIndex());

        if (exists) {
            throw new ModuleOrderException("Module order already exists");
        }

        Module module = new Module();

        module.setTitle(request.title());
        module.setDescription(request.description());
        module.setOrderIndex(request.orderIndex());
        module.setCourse(course);
        Module savedModule = moduleRepository.save(module);

        return mapToResponse(savedModule);
    }

    public ModuleResponse update(Long id, ModuleUpdateRequest request) {

        Module module = moduleRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Module not found"));

        Course course = courseRepository
                .findById(request.courseId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Course not found"));

        // Перевірка чи вже існує модуль з таким індексом
        Module existingModule = moduleRepository
                        .findByCourseIdAndOrderIndex(request.courseId(), request.orderIndex());
        if (existingModule != null && !existingModule.getId().equals(id)) {
            throw new ModuleOrderException("Module order already exists");
        }

        module.setTitle(request.title());
        module.setDescription(request.description());
        module.setOrderIndex(request.orderIndex());
        module.setCourse(course);


        Module updatedModule = moduleRepository.save(module);

        return mapToResponse(updatedModule);
    }

    public void delete(Long id) {
        moduleRepository.deleteById(id);
    }

    public ModuleResponse addModuleToCourse(Long courseId, Long moduleId) {

        Course course = courseRepository
                .findById(courseId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Course not found"));

        Module module = moduleRepository
                .findById(moduleId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Module not found"));

        module.setCourse(course);

        Module savedModule = moduleRepository.save(module);

        return mapToResponse(savedModule);
    }

    public void removeModuleFromCourse(Long courseId, Long moduleId) {

        Module module = moduleRepository
                .findById(moduleId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Module not found"));

        // Якщо курс існує і прив'язаний до цього модуля - відв'язуємо
        if (module.getCourse() != null &&
                module.getCourse()
                        .getId()
                        .equals(courseId)) {

            module.setCourse(null);

            moduleRepository.save(module);
        }
    }

    private ModuleResponse mapToResponse(
            Module module) {

        return new ModuleResponse(
                module.getId(),
                module.getTitle(),
                module.getDescription(),
                module.getOrderIndex(),
                module.getCourse() != null
                        ? module.getCourse().getId()
                        : null
        );
    }
}
