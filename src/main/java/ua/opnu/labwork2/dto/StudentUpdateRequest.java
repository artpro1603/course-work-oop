package ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record StudentUpdateRequest(

        @Schema(
                description = "Ім'я студента",
                example = "Артем",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank
        @Size(min = 2, max = 50)
        String firstName,

        @Schema(
                description = "Прізвище студента",
                example = "Балик",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank
        @Size(min = 2, max = 50)
        String lastName,

        @Schema(
                description = "Електронна пошта студента",
                example = "balyk@op.edu.ua",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank
        @Email
        @Size(max = 100)
        String email,

        @Schema(
                description = "Дата реєстрації студента",
                example = "2026-06-03",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @PastOrPresent
        LocalDate registrationDate
) {
}