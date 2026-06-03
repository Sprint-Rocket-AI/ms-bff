package cl.sprint_rocket_ai.ms_bff.usuario.infrastructure.adapters.in.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Solicitud para crear o actualizar un usuario")
public record CreateUserRequest(
        @Schema(description = "Nombre de usuario único", example = "john_doe")
        @NotBlank(message = "El username no puede estar vacío")
        String username,

        @Schema(description = "Correo electrónico del usuario", example = "john@example.com")
        @NotBlank(message = "El email no puede estar vacío")
        @Email(message = "El email debe tener un formato válido")
        String email,

        @Schema(description = "Contraseña temporal del usuario")
        @NotBlank(message = "La contraseña temporal no puede estar vacía")
        String passwordTemporal

) {}

