package cl.sprint_rocket_ai.ms_bff.usuario.infrastructure.adapters.in.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Respuesta con datos del usuario")
public record UserResponse(
        @Schema(description = "Nombre de usuario único", example = "john_doe")
        String username,

        @Schema(description = "Correo electrónico del usuario", example = "john@example.com")
        String email,

        @Schema(description = "Indica si el usuario está habilitado", example = "true")
        Boolean enabled,

        @Schema(description = "Estado del usuario", example = "CONFIRMED")
        String status
) {}

