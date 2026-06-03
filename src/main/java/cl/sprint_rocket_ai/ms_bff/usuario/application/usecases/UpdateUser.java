package cl.sprint_rocket_ai.ms_bff.usuario.application.usecases;

import cl.sprint_rocket_ai.ms_bff.usuario.domain.ports.UserPortOut;
import cl.sprint_rocket_ai.ms_bff.usuario.infrastructure.adapters.in.dtos.CreateUserRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public final class UpdateUser {
    private static final Logger log = LoggerFactory.getLogger(UpdateUser.class);
    private final UserPortOut userPortOut;

    public UpdateUser(UserPortOut userPortOut) {
        this.userPortOut = userPortOut;
    }

    public Mono<Void> execute(CreateUserRequest request) {
        log.info("Inicio de actualización de usuario con username: {}", request.username());
        return userPortOut.updateUser(request)
                .doOnSuccess(ignored -> log.info("Usuario actualizado exitosamente con username: {}", request.username()));
    }
}

