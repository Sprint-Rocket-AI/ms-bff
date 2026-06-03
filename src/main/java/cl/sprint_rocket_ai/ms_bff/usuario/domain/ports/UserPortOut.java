package cl.sprint_rocket_ai.ms_bff.usuario.domain.ports;
import cl.sprint_rocket_ai.ms_bff.usuario.infrastructure.adapters.in.dtos.CreateUserRequest;
import cl.sprint_rocket_ai.ms_bff.usuario.infrastructure.adapters.in.dtos.UserResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
public interface UserPortOut {
    Mono<Void> createUser(CreateUserRequest request);
    Mono<Void> updateUser(CreateUserRequest request);
    Mono<Void> deleteUser(String username);
    Mono<UserResponse> getUser(String username);
    Flux<UserResponse> listUsers();
}
