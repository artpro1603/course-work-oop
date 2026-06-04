package ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

public record EnrollmentResponse(

        @Schema(
                description = "Ідентифікатор запису",
                example = "1"
        )
        Long id,

        @Schema(
                description = "ID студента",
                example = "1"
        )
        Long studentId,

        @Schema(
                description = "ID курсу",
                example = "2"
        )
        Long courseId,

        @Schema(
                description = "Дата запису",
                example = "2026-06-01"
        )
        LocalDate enrollmentDate,

        @Schema(
                description = "Дата завершення",
                example = "2028-06-21"
        )
        LocalDate completionDate,

        @Schema(
                description = "Прогрес у відсотках",
                example = "75"
        )
        Integer progress
) {}
