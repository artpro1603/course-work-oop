package ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record EnrollmentCreateRequest(

        @Schema(
                description = "Ідентифікатор студента",
                example = "1",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotNull
        @Positive
        Long studentId,

        @Schema(
                description = "Ідентифікатор курсу",
                example = "2",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotNull
        @Positive
        Long courseId,

        @Schema(
                description = "Дата запису на курс",
                example = "2026-06-01",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotNull
        @PastOrPresent
        LocalDate enrollmentDate,

        @Schema(
                description = "Дата завершення курсу",
                example = "2028-06-21"
        )
        LocalDate completionDate,

        @Schema(
                description = "Прогрес проходження курсу у відсотках",
                example = "50",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotNull
        @Min(0)
        @Max(100)
        Integer progress
) {}