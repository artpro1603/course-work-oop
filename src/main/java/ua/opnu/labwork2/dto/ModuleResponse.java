package ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public record ModuleResponse(

        @Schema(
                description = "Унікальний ідентифікатор модуля",
                example = "1"
        )
        Long id,

        @Schema(
                description = "Назва модуля",
                example = "Основи Java"
        )
        String title,

        @Schema(
                description = "Опис модуля",
                example = "Вивчення базових конструкцій мови Java"
        )
        String description,

        @Schema(
                description = "Порядковий номер модуля",
                example = "1"
        )
        Integer orderIndex,

        @Schema(
                description = "Ідентифікатор курсу",
                example = "1"
        )
        Long courseId
) {
}