package cl.sprint_rocket_ai.ms_bff.usuario.domain.models;

public record Usuario(
        String username,
        String email,
        String passwordTemporal,
        Boolean enabled,
        String status
) {
}

