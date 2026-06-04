package ua.opnu.labwork2.exceptions;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.Map;
@Schema(name = "ApiErrorResponse",
        description = "Стандартизована структура відповіді сервера при виникненні помилки")
public record ApiErrorResponse(

        @Schema(description = "Дата та час виникнення помилки", example = "2026-06-04T20:30:00")
        LocalDateTime timestamp,

        @Schema(description = "HTTP статус-код помилки", example = "404")
        int status,

        @Schema(description = "Назва HTTP-помилки", example = "Not Found")
        String error,

        @Schema(description = "Текст повідомлення про помилку", example = "Course not found")
        String message,

        @Schema(description = "URL запиту, під час якого виникла помилка", example = "/courses/123")
        String path,

        @Schema(description = "Помилки валідації полів. Заповнюється лише для помилок валідації",
                example = "{\"title\":\"Course title must not be empty\",\"level\":\"Course level is invalid\"}")
        Map<String, String> errors

) {
}
