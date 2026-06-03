package cl.sprint_rocket_ai.ms_bff.usuario.infrastructure.adapters.in.rest;

import cl.sprint_rocket_ai.ms_bff.usuario.infrastructure.adapters.in.dtos.CreateUserRequest;
import cl.sprint_rocket_ai.ms_bff.usuario.infrastructure.adapters.in.dtos.UserResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Tag(name = "Usuarios", description = "Gestión de usuarios")
public interface UserController {

    @Operation(summary = "Crear usuario")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Creado"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    Mono<ResponseEntity<Void>> createUser(@Valid @RequestBody CreateUserRequest request);

    @Operation(summary = "Actualizar usuario")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Actualizado"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "404", description = "No encontrado")
    })
    Mono<ResponseEntity<Void>> updateUser(@Valid @RequestBody CreateUserRequest request);

    @Operation(summary = "Eliminar usuario")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Eliminado"),
            @ApiResponse(responseCode = "404", description = "No encontrado")
    })
    Mono<ResponseEntity<Void>> deleteUser(@PathVariable String username);

    @Operation(summary = "Obtener usuario")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Usuario encontrado"),
            @ApiResponse(responseCode = "404", description = "No encontrado")
    })
    Mono<ResponseEntity<UserResponse>> getUser(@PathVariable String username);

    @Operation(summary = "Listar usuarios")
    @ApiResponse(responseCode = "200", description = "Lista de usuarios")
    Flux<UserResponse> listUsers();
}

