package cl.sprint_rocket_ai.ms_bff.usuario.application.usecases;

import cl.sprint_rocket_ai.ms_bff.usuario.domain.ports.UserPortOut;
import cl.sprint_rocket_ai.ms_bff.usuario.infrastructure.adapters.in.dtos.UserResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public final class ListUsers {
    private static final Logger log = LoggerFactory.getLogger(ListUsers.class);
    private final UserPortOut userPortOut;

    public ListUsers(UserPortOut userPortOut) {
        this.userPortOut = userPortOut;
    }

    public Flux<UserResponse> execute() {
        log.info("Inicio de listado de usuarios");
        return userPortOut.listUsers()
                .doOnComplete(() -> log.info("Listado de usuarios obtenido exitosamente"));
    }
}

