package ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record ModuleCreateRequest(

        @Schema(
                description = "Назва модуля",
                example = "Основи Java",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank
        @Size(min = 3, max = 150)
        String title,

        @Schema(
                description = "Опис модуля",
                example = "Вивчення базових конструкцій мови Java",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank
        @Size(min = 10, max = 1000)
        String description,

        @Schema(
                description = "Порядковий номер модуля в курсі",
                example = "1",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @Positive
        Integer orderIndex,

        @Schema(
                description = "Ідентифікатор курсу",
                example = "1",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @Positive
        Long courseId
) {
}
