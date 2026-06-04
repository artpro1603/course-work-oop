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
import ua.opnu.labwork2.dto.InstructorCreateRequest;
import ua.opnu.labwork2.dto.InstructorResponse;
import ua.opnu.labwork2.dto.InstructorUpdateRequest;
import ua.opnu.labwork2.exceptions.ApiErrorResponse;
import ua.opnu.labwork2.services.InstructorService;

import java.util.List;

@RestController
@Tag(
        name = "Управління інструкторами",
        description = "Створення, редагування, перегляд й видалення інструкторів."
)
public class InstructorController {

    private final InstructorService instructorService;

    @Autowired
    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    @PostMapping("/instructors")
    @Operation(
            summary = "Створити інструктора",
            description = "Створює нового інструктора. Email повинен бути унікальним."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200", description = "Інструктора успішно створено",
                    content = @Content(schema = @Schema(implementation = InstructorResponse.class))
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
    public ResponseEntity<InstructorResponse> addInstructor (
            @Valid @RequestBody InstructorCreateRequest request) {
        return ResponseEntity.ok(instructorService.create(request));
    }

    @GetMapping("/instructors")
    @Operation(
            summary = "Отримати всіх інструкторів",
            description = "Повертає список усіх інструкторів"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200", description = "Успішно виведено"
            )
    })
    public ResponseEntity<List<InstructorResponse>> getAllInstructors () {
        return ResponseEntity.ok(instructorService.getAll());
    }

    @GetMapping("/instructors/{id}")
    @Operation(
            summary = "Отримати інструктора за ID",
            description = "Повертає інформацію про інструктора"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200", description = "Інструктора знайдено",
                    content = @Content(schema = @Schema(implementation = InstructorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404", description = "Інструктора не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
    })
    public ResponseEntity<InstructorResponse> getInstructorById (@PathVariable Long id) {
        return ResponseEntity.ok(instructorService.getById(id));
    }

    @PutMapping("/instructors/{id}")
    @Operation(
            summary = "Оновити інструктора",
            description = "Оновлює інформацію про інструктора"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200", description = "Інструктора оновлено",
                    content = @Content(schema = @Schema(implementation = InstructorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404", description = "Інструктора не знайдено"
            ),
            @ApiResponse(
                    responseCode = "409", description = "Email вже існує"
            )
    })
    public ResponseEntity<InstructorResponse> updateInstructor (
            @PathVariable Long id,
            @Valid @RequestBody InstructorUpdateRequest request) {
        return ResponseEntity.ok(instructorService.update(id, request));
    }

    @DeleteMapping("/instructors/{id}")
    @Operation(
            summary = "Видалити інструктора",
            description = "Видаляє інструктора"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200", description = "Інструктора видалено"
            ),
            @ApiResponse(
                    responseCode = "404", description = "Інструктора не знайдено"
            )
    })
    public ResponseEntity<String> deleteInstructor (@PathVariable Long id) {
        instructorService.delete(id);
        return ResponseEntity.ok("Instructor deleted");
    }

    @GetMapping("/instructors/{id}/courses")
    @Operation(
            summary = "Отримати курси інструктора",
            description = "Повертає всі курси певного інструктора"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200", description = "Список курсів отримано"
            ),
            @ApiResponse(
                    responseCode = "404", description = "Інструктора не знайдено"
            )
    })
    public ResponseEntity<List<CourseResponse>> getInstructorCourses (@PathVariable Long id) {
        return ResponseEntity.ok(instructorService.getInstructorCourses(id));
    }
}
