package cl.sprint_rocket_ai.ms_bff.commons.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Respuesta de error de la API")
public record ApiErrorResponse(
        @Schema(description = "Código de estado HTTP", example = "400")
        int status,

        @Schema(description = "Tipo de error", example = "Bad Request")
        String error,

        @Schema(description = "Mensaje descriptivo del error", example = "El username no puede estar vacío")
        String message
) {}

