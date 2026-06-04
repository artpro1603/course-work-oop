package ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;


public record StudentResponse(

        @Schema(
                description = "Унікальний ідентифікатор студента",
                example = "1"
        )
        Long id,

        @Schema(
                description = "Ім'я студента",
                example = "Артем"
        )
        String firstName,

        @Schema(
                description = "Прізвище студента",
                example = "Балик"
        )
        String lastName,

        @Schema(
                description = "Електронна пошта студента",
                example = "balyk@od.edu.ua"
        )
        String email,

        @Schema(
                description = "Дата реєстрації студента",
                example = "2026-06-03"
        )
        LocalDate registrationDate
) {
}