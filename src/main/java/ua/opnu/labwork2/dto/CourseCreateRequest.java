package ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record CourseCreateRequest(

        @Schema(
                description = "Назва курсу",
                example = "Java Basics",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank
        @Size(min = 3, max = 150)
        String title,

        @Schema(
                description = "Опис курсу",
                example = "Базовий курс програмування мовою Java. Ознайомлення з основами об'єктно орієнтованого програмування.",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank
        @Size(min = 20, max = 2000)
        String description,

        @Schema(
                description = "Рівень складності курсу",
                example = "BEGINNER",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank
        @Pattern(regexp = "BEGINNER|INTERMEDIATE|ADVANCED")
        String level,

        @Schema(
                description = "Дата створення курсу",
                example = "2026-06-01"
        )
        @PastOrPresent
        LocalDate createdDate,

        @Schema(
                description = "Ідентифікатор викладача",
                example = "1",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @Positive
        Long instructorId
) {}