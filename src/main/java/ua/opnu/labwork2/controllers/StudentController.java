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
import ua.opnu.labwork2.dto.CourseResponse;
import ua.opnu.labwork2.dto.StudentCreateRequest;
import ua.opnu.labwork2.dto.StudentResponse;
import ua.opnu.labwork2.dto.StudentUpdateRequest;
import ua.opnu.labwork2.exceptions.ApiErrorResponse;
import ua.opnu.labwork2.services.StudentService;

import java.util.List;
import java.util.Set;

@RestController
@Tag(
        name = "Управління студентами",
        description = "Створення, редагування, перегляд й видалення студентів."
)
public class StudentController {

    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/students")
    @Operation(
            summary = "Створити студента",
            description = "Створює нового студента. Email повинен бути унікальним."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200", description = "Студента створено",
                    content = @Content(schema = @Schema(implementation = StudentResponse.class))
            ),
            @ApiResponse(
                    responseCode = "400", description = "Помилка валідації",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "409", description = "Email вже існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public ResponseEntity<StudentResponse> addStudent(@Valid @RequestBody StudentCreateRequest request) {
        return ResponseEntity.ok(studentService.create(request));
    }

    @GetMapping("/students")
    @Operation(
            summary = "Отримати всіх студентів",
            description = "Повертає список усіх студентів"
    )
    public ResponseEntity<List<StudentResponse>> getAllStudents () {
        return ResponseEntity.ok(studentService.getAll());
    }

    @GetMapping("/students/{id}")
    @Operation(
            summary = "Отримати студента за ID",
            description = "Повертає інформацію про студента"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200", description = "Студента знайдено"
            ),
            @ApiResponse(
                    responseCode = "404", description = "Студента не знайдено"
            )
    })
    public ResponseEntity<StudentResponse> getStudentById (@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getById(id));
    }

    @PutMapping("/students/{id}")
    @Operation(
            summary = "Оновити студента",
            description = "Оновлює інформацію про студента"
    )
    public ResponseEntity<StudentResponse> updateStudent (@PathVariable Long id,
                                                          @Valid
                                                          @RequestBody StudentUpdateRequest request) {
        return ResponseEntity.ok(studentService.update(id, request));
    }

    @DeleteMapping("/students/{id}")
    @Operation(
            summary = "Видалити студента",
            description = "Видаляє студента"
    )
    public ResponseEntity<String> deleteStudent (@PathVariable Long id) {
        studentService.delete(id);
        return ResponseEntity.ok("Student deleted");
    }

    @GetMapping("/students/{id}/courses")
    @Operation(
            summary = "Отримати курси студента",
            description = "Повертає всі курси, на які записаний студент"
    )
    public ResponseEntity<Set<CourseResponse>> getStudentCourses (@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentCourses(id));
    }
}
