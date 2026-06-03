package cl.sprint_rocket_ai.ms_bff.usuario.application.usecases;

import cl.sprint_rocket_ai.ms_bff.usuario.domain.ports.UserPortOut;
import cl.sprint_rocket_ai.ms_bff.usuario.infrastructure.adapters.in.dtos.CreateUserRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public final class CreateUser {
    private static final Logger log = LoggerFactory.getLogger(CreateUser.class);
    private final UserPortOut userPortOut;

    public CreateUser(UserPortOut userPortOut) {
        this.userPortOut = userPortOut;
    }

    public Mono<Void> execute(CreateUserRequest request) {
        log.info("Inicio de creación de nuevo usuario con username: {}, email: {}", request.username(), request.email());
        return userPortOut.createUser(request)
                .doOnSuccess(ignored -> log.info(
                        "Usuario creado exitosamente con username: {}, email: {}",
                        request.username(),
                        request.email()
                ));
    }
}

