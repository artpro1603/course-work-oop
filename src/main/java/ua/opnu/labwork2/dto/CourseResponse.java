package ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

public record CourseResponse(

        @Schema(
                description = "Ідентифікатор курсу",
                example = "1"
        )
        Long id,

        @Schema(
                description = "Назва курсу",
                example = "Java Basics"
        )
        String title,

        @Schema(
                description = "Опис курсу",
                example = "Базовий курс програмування мовою Java. Ознайомлення з основами об'єктно орієнтованого програмування."
        )
        String description,

        @Schema(
                description = "Рівень складності",
                example = "BEGINNER"
        )
        String level,

        @Schema(
                description = "Дата створення курсу",
                example = "2026-05-01"
        )
        LocalDate createdDate,

        @Schema(
                description = "ID викладача"
        )
        Long instructorId
) {}