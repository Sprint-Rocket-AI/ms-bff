package cl.sprint_rocket_ai.ms_bff.usuario.infrastructure.adapters.in.rest;

import cl.sprint_rocket_ai.ms_bff.usuario.application.usecases.CreateUser;
import cl.sprint_rocket_ai.ms_bff.usuario.application.usecases.DeleteUser;
import cl.sprint_rocket_ai.ms_bff.usuario.application.usecases.GetUser;
import cl.sprint_rocket_ai.ms_bff.usuario.application.usecases.ListUsers;
import cl.sprint_rocket_ai.ms_bff.usuario.application.usecases.UpdateUser;
import cl.sprint_rocket_ai.ms_bff.usuario.infrastructure.adapters.in.dtos.CreateUserRequest;
import cl.sprint_rocket_ai.ms_bff.usuario.infrastructure.adapters.in.dtos.UserResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("api/v1/usuarios")
public class UserRestController implements UserController {

    private final CreateUser createUser;
    private final GetUser getUser;
    private final ListUsers listUsers;
    private final UpdateUser updateUser;
    private final DeleteUser deleteUser;

    public UserRestController(CreateUser createUser, GetUser getUser,
                              ListUsers listUsers, UpdateUser updateUser,
                              DeleteUser deleteUser) {
        this.createUser = createUser;
        this.getUser = getUser;
        this.listUsers = listUsers;
        this.updateUser = updateUser;
        this.deleteUser = deleteUser;
    }

    @Override
    @PostMapping
    public Mono<ResponseEntity<Void>> createUser(@RequestBody CreateUserRequest request) {
        return createUser.execute(request)
                .thenReturn(ResponseEntity.status(HttpStatus.CREATED).build());
    }

    @Override
    @PutMapping
    public Mono<ResponseEntity<Void>> updateUser(@RequestBody CreateUserRequest request) {
        return updateUser.execute(request)
                .thenReturn(ResponseEntity.ok().build());
    }

    @Override
    @DeleteMapping("/{username}")
    public Mono<ResponseEntity<Void>> deleteUser(@PathVariable String username) {
        return deleteUser.execute(username)
                .thenReturn(ResponseEntity.noContent().build());
    }

    @Override
    @GetMapping("/{username}")
    public Mono<ResponseEntity<UserResponse>> getUser(@PathVariable String username) {
        return getUser.execute(username)
                .map(ResponseEntity::ok);
    }

    @Override
    @GetMapping
    public Flux<UserResponse> listUsers() {
        return listUsers.execute();
    }
}

