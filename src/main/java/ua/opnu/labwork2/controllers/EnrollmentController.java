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
import ua.opnu.labwork2.dto.EnrollmentCreateRequest;
import ua.opnu.labwork2.dto.EnrollmentProgressUpdateRequest;
import ua.opnu.labwork2.dto.EnrollmentResponse;
import ua.opnu.labwork2.exceptions.ApiErrorResponse;
import ua.opnu.labwork2.services.EnrollmentService;

import java.util.List;

@RestController
@Tag(
        name = "Управління записами на курси",
        description = "Створення, редагування, перегляд й видалення зарахувань на курси."
)
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    @Autowired
    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @PostMapping("/enrollments")
    @Operation(
            summary = "Записати студента на курс",
            description = """
                Записує студента на курс. Один студент не може бути
                зарахований на той самий курс двічі.
                """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200", description = "Запис створено успішно",
                    content = @Content(schema = @Schema(implementation = EnrollmentResponse.class))
            ),
            @ApiResponse(
                    responseCode = "400", description = "Помилка валідації",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404", description = "Студента або курс не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "409", description = "Студент вже записаний на курс",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public ResponseEntity<EnrollmentResponse> enrollStudent(@Valid @RequestBody EnrollmentCreateRequest request) {
        return ResponseEntity.ok(enrollmentService.create(request));
    }

    @GetMapping("/enrollments")
    @Operation(
            summary = "Вивести усі записи",
            description = "Виводить усі записи."
    )
    public ResponseEntity<List<EnrollmentResponse>> getEnrollments() {
        return ResponseEntity.ok(enrollmentService.getAll());
    }

    @GetMapping("/enrollments/{id}")
    @Operation(
            summary = "Отримати запис за id",
            description = "Повертає інформацію про запис за його ID"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200", description = "Запис знайдено"
            ),
            @ApiResponse(
                    responseCode = "404", description = "Запис не знайдено"
            )
    })
    public ResponseEntity<EnrollmentResponse> getEnrollmentById(@PathVariable Long id) {
        return ResponseEntity.ok(enrollmentService.getById(id));
    }

    @PutMapping("/enrollments/{id}/progress")
    @Operation(
            summary = "Оновити прогрес курсу",
            description = "Оновлює прогрес проходження курсу студентом"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200", description = "Прогрес успішно оновлено"
            ),
            @ApiResponse(
                    responseCode = "404", description = "Запис не знайдено"
            ),
            @ApiResponse(
                    responseCode = "400", description = "Некоректне значення прогресу"
            )
    })
    public ResponseEntity<EnrollmentResponse> updateEnrollment(@PathVariable Long id, @Valid @RequestBody EnrollmentProgressUpdateRequest request) {
        return ResponseEntity.ok(enrollmentService.updateProgress(id, request));
    }

    @DeleteMapping("/enrollments/{id}")
    @Operation(
            summary = "Видалити запис",
            description = "Видаляє запис студента на курс"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200", description = "Запис успішно видалено"
            ),
            @ApiResponse(
                    responseCode = "404", description = "Запис не знайдено"
            )
    })
    public ResponseEntity<String> deleteEnrollment(@PathVariable Long id) {
        enrollmentService.delete(id);
        return ResponseEntity.ok("Enrollment deleted");
    }
}
