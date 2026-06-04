package ua.opnu.labwork2.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork2.dto.*;
import ua.opnu.labwork2.exceptions.ApiErrorResponse;
import ua.opnu.labwork2.services.CourseService;

import java.util.List;
import java.util.Set;

@RestController
@Tag(
        name = "Управління курсами",
        description = "Створення, редагування, перегляд й видалення курсів."
)
public class CourseController {

    private final CourseService courseService;

    @Autowired
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping("/courses")
    @Operation(
            summary = "Створити курс",
            description = "Створює новий курс та прив'язує його до викладача. Викладач повинен існувати."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200", description = "Курс успішно створений",
                    content = @Content(schema = @Schema(implementation = CourseResponse.class))
            ),
            @ApiResponse(
                    responseCode = "400", description = "Помилка валідації",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404", description = "Викладача з вказаним id не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public ResponseEntity<CourseResponse> addCourse(
            @Valid
            @RequestBody CourseCreateRequest request) {
        return ResponseEntity.ok(courseService.create(request));
    }

    @GetMapping("/courses")
    @Operation(
            summary = "Вивести усі курс",
            description = "Виводить усі курси"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200", description = "Усі курси успішно виведено"
            )
    })
    public ResponseEntity<List<CourseResponse>> getAllCourse() {
        return ResponseEntity.ok(courseService.getAll());
    }

    @GetMapping("/courses/{id}")
    @Operation(
            summary = "Вивести курс за вказаним id",
            description = "Виводить інформацію про курс за вказаним id."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200", description = "Курс успішно знайдено"
            ),
            @ApiResponse(
                    responseCode = "404", description = "Курс не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public ResponseEntity<CourseResponse> getCourse(@PathVariable Long id) {
        return ResponseEntity.ok(courseService.getById(id));
    }

    @PutMapping("/courses/{id}")
    @Operation(
            summary = "Оновити курс",
            description = "Оновлює вже існуючий курс."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200", description = "Курс успішно оновлено"
            ),
            @ApiResponse(
                    responseCode = "400", description = "Помилка валідації"
            ),
            @ApiResponse(
                    responseCode = "404", description = "Курс не знайдено"
            )
    })
    public ResponseEntity<CourseResponse> updateCourse(
            @PathVariable Long id,
            @Valid @RequestBody CourseUpdateRequest request) {
        return ResponseEntity.ok(courseService.update(id, request));
    }

    @DeleteMapping("/courses/{id}")
    @Operation(
            summary = "Видалити курс",
            description = "Видаляє існуючий курс."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200", description = "Курс успішно видалено"
            ),
            @ApiResponse(
                    responseCode = "404", description = "Курс не знайдено"
            )
    })
    public ResponseEntity<String> deleteCourse(@PathVariable Long id) {
        courseService.delete(id);
        return ResponseEntity.ok("Course deleted");
    }

    @GetMapping("/courses/instructor/{instructorId}")
    @Operation(
            summary = "Отримати курси викладача",
            description = "Повертає усі курси вказаного викладача"
    )
    public ResponseEntity<List<CourseResponse>> getCourseByInstructor(@PathVariable Long instructorId) {
        return ResponseEntity.ok(courseService.getByInstructor(instructorId));
    }

    @GetMapping("/courses/{id}/modules")
    @Operation(
            summary = "Отримати усі модулі курсу",
            description = "Повертає усі модулі вказаного курсу"
    )
    public ResponseEntity<List<ModuleResponse>> getCourseModules(@PathVariable Long id) {
        return ResponseEntity.ok(courseService.getCourseModules(id));
    }

    @GetMapping("/courses/{id}/students")
    @Operation(
            summary = "Отримати студентів курсу",
            description = "Повертає усіх студентів вказаного курсу"
    )
    public ResponseEntity<Set<StudentResponse>> getCourseStudents(@PathVariable Long id) {
        return ResponseEntity.ok(courseService.getCourseStudents(id));
    }
}
