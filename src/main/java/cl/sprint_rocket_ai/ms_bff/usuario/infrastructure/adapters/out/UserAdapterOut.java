package cl.sprint_rocket_ai.ms_bff.usuario.infrastructure.adapters.out;

import cl.sprint_rocket_ai.ms_bff.usuario.domain.ports.UserPortOut;
import cl.sprint_rocket_ai.ms_bff.usuario.infrastructure.adapters.in.dtos.CreateUserRequest;
import cl.sprint_rocket_ai.ms_bff.usuario.infrastructure.adapters.in.dtos.UserResponse;
import cl.sprint_rocket_ai.ms_bff.usuario.infrastructure.cognito.UserCognitoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class UserAdapterOut implements UserPortOut {

    private static final Logger log = LoggerFactory.getLogger(UserAdapterOut.class);
    private final UserCognitoRepository cognitoRepository;

    public UserAdapterOut(UserCognitoRepository cognitoRepository) {
        this.cognitoRepository = cognitoRepository;
    }

    @Override
    public Mono<Void> createUser(CreateUserRequest request) {
        log.info("Creando usuario en Cognito con username: {}, email: {}", request.username(), request.email());
        return cognitoRepository.createUser(request)
                .doOnSuccess(ignored -> log.info("Usuario creado correctamente en Cognito con username: {}", request.username()))
                .doOnError(error -> log.error("Error al crear usuario en Cognito con username: {}", request.username(), error));
    }

    @Override
    public Mono<Void> updateUser(CreateUserRequest request) {
        log.info("Actualizando usuario en Cognito con username: {}, email: {}", request.username(), request.email());
        return cognitoRepository.updateUser(request)
                .doOnSuccess(ignored -> log.info("Usuario actualizado correctamente en Cognito con username: {}", request.username()))
                .doOnError(error -> log.error("Error al actualizar usuario en Cognito con username: {}", request.username(), error));
    }

    @Override
    public Mono<Void> deleteUser(String username) {
        log.info("Eliminando usuario en Cognito con username: {}", username);
        return cognitoRepository.deleteUser(username)
                .doOnSuccess(ignored -> log.info("Usuario eliminado correctamente en Cognito con username: {}", username))
                .doOnError(error -> log.error("Error al eliminar usuario en Cognito con username: {}", username, error));
    }

    @Override
    public Mono<UserResponse> getUser(String username) {
        log.info("Obteniendo usuario desde Cognito con username: {}", username);
        return cognitoRepository.getUser(username)
                .doOnSuccess(ignored -> log.info("Usuario obtenido correctamente desde Cognito con username: {}", username))
                .doOnError(error -> log.error("Error al obtener usuario desde Cognito con username: {}", username, error));
    }

    @Override
    public Flux<UserResponse> listUsers() {
        log.info("Listando usuarios desde Cognito");
        return cognitoRepository.listUsers()
                .doOnComplete(() -> log.info("Listado de usuarios completado desde Cognito"))
                .doOnError(error -> log.error("Error al listar usuarios desde Cognito", error));
    }
}

