package ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public record InstructorResponse(

        @Schema(
                description = "Унікальний ідентифікатор інструктора",
                example = "1"
        )
        Long id,

        @Schema(
                description = "Ім'я інструктора",
                example = "Іван"
        )
        String firstName,

        @Schema(
                description = "Прізвище інструктора",
                example = "Шевченко"
        )
        String lastName,

        @Schema(
                description = "Електронна пошта інструктора",
                example = "ivan@opnu.ua"
        )
        String email,

        @Schema(
                description = "Спеціалізація інструктора",
                example = "Java Backend розробник"
        )
        String specialisation
) {
}
