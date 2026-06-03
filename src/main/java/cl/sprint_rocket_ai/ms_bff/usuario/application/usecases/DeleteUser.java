package cl.sprint_rocket_ai.ms_bff.usuario.application.usecases;

import cl.sprint_rocket_ai.ms_bff.usuario.domain.ports.UserPortOut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public final class DeleteUser {
    private static final Logger log = LoggerFactory.getLogger(DeleteUser.class);
    private final UserPortOut userPortOut;

    public DeleteUser(UserPortOut userPortOut) {
        this.userPortOut = userPortOut;
    }

    public Mono<Void> execute(String username) {
        log.info("Inicio de eliminación de usuario con username: {}", username);
        return userPortOut.deleteUser(username)
                .doOnSuccess(ignored -> log.info("Usuario eliminado exitosamente con username: {}", username));
    }
}

