package ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record InstructorUpdateRequest(

        @Schema(
                description = "Ім'я інструктора",
                example = "Іван",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank
        @Size(min = 2, max = 50)
                String firstName,

        @Schema(
                description = "Прізвище інструктора",
                example = "Шевченко",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank
        @Size(min = 2, max = 50)
        String lastName,

        @Schema(
                description = "Електронна пошта інструктора",
                example = "ivan@opnu.ua",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank
        @Email
        @Size(max = 100)
        String email,

        @Schema(
                description = "Спеціалізація інструктора",
                example = "Java Backend розробник",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank
        @Size(min = 3, max = 100)
        String specialisation
) {
}
