package cl.sprint_rocket_ai.ms_bff.usuario.application.usecases;

import cl.sprint_rocket_ai.ms_bff.usuario.domain.ports.UserPortOut;
import cl.sprint_rocket_ai.ms_bff.usuario.infrastructure.adapters.in.dtos.UserResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public final class GetUser {
    private static final Logger log = LoggerFactory.getLogger(GetUser.class);
    private final UserPortOut userPortOut;

    public GetUser(UserPortOut userPortOut) {
        this.userPortOut = userPortOut;
    }

    public Mono<UserResponse> execute(String username) {
        log.info("Inicio de búsqueda de usuario con username: {}", username);
        return userPortOut.getUser(username)
                .doOnSuccess(ignored -> log.info("Usuario obtenido exitosamente con username: {}", username));
    }
}

