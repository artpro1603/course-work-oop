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
import ua.opnu.labwork2.dto.ModuleCreateRequest;
import ua.opnu.labwork2.dto.ModuleResponse;
import ua.opnu.labwork2.dto.ModuleUpdateRequest;
import ua.opnu.labwork2.services.CourseService;
import ua.opnu.labwork2.services.ModuleService;

import java.util.List;

@RestController
@Tag(
        name = "Управління модулями",
        description = "Створення, редагування, перегляд й видалення модулів."
)
public class ModuleController {

    private final ModuleService moduleService;

    @Autowired
    public ModuleController(ModuleService moduleService, CourseService courseService) {
        this.moduleService = moduleService;
    }

    @PostMapping("/modules")
    @Operation(
            summary = "Створити модуль",
            description = """
                Створює новий модуль курсу. Course повинен існувати.
                OrderIndex повинен бути унікальним у межах одного курсу.
                """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200", description = "Модуль створено",
                    content = @Content(schema = @Schema(implementation = ModuleResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404", description = "Курс не знайдено"
            ),
            @ApiResponse(
                    responseCode = "409", description = "Модуль з таким orderIndex вже існує"
            )
    })
    public ResponseEntity<ModuleResponse> addModule(@Valid @RequestBody ModuleCreateRequest request) {
        return ResponseEntity.ok(moduleService.create(request));
    }

    @GetMapping("/modules")
    @Operation(
            summary = "Отримати всі модулі",
            description = "Повертає список усіх модулів"
    )
    public ResponseEntity<List<ModuleResponse>> getAllModules() {
        return ResponseEntity.ok(moduleService.getAll());
    }

    @GetMapping("/modules/{id}")
    @Operation(
            summary = "Отримати модуль за ID",
            description = "Повертає інформацію про модуль"
    )
    public ResponseEntity<ModuleResponse> getModuleById(@PathVariable Long id) {
        return ResponseEntity.ok(moduleService.getById(id));
    }

    @PutMapping("/modules/{id}")
    @Operation(
            summary = "Оновити модуль",
            description = "Оновлює інформацію про модуль"
    )
    public ResponseEntity<ModuleResponse> updateModule(@PathVariable Long id,
                                                       @Valid @RequestBody ModuleUpdateRequest request) {
        return ResponseEntity.ok(moduleService.update(id, request));
    }

    @DeleteMapping("/modules/{id}")
    @Operation(
            summary = "Видалити модуль",
            description = "Видаляє модуль із системи"
    )
    public ResponseEntity<String> deleteModule(@PathVariable Long id) {
        moduleService.delete(id);
        return ResponseEntity.ok("Module deleted");
    }

    @PostMapping("/courses/{id}/modules/{moduleId}")
    @Operation(
            summary = "Прив'язати модуль до курсу",
            description = "Призначає існуючий модуль до існуючого курсу"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200", description = "Модуль успішно прив'язано"
            ),
            @ApiResponse(
                    responseCode = "404", description = "Курс або модуль не знайдено"
            )
    })
    public ResponseEntity<ModuleResponse> addModuleToCourse(@PathVariable Long id, @PathVariable Long moduleId) {
        return ResponseEntity.ok(moduleService.addModuleToCourse(id, moduleId));
    }

    @DeleteMapping("/courses/{id}/modules/{moduleId}")
    @Operation(
            summary = "Відв'язати модуль від курсу",
            description = "Видаляє зв'язок між курсом та модулем"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200", description = "Модуль успішно відв'язано"
            ),
            @ApiResponse(
                    responseCode = "404", description = "Модуль не знайдено"
            )
    })
    public ResponseEntity<String> deleteModuleFromCourse(@PathVariable Long id, @PathVariable Long moduleId) {
        moduleService.removeModuleFromCourse(id, moduleId);
        return ResponseEntity.ok("Module removed");
    }
}
