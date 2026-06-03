package cl.sprint_rocket_ai.ms_bff.usuario.infrastructure.cognito;

import cl.sprint_rocket_ai.ms_bff.commons.config.CognitoProperties;
import cl.sprint_rocket_ai.ms_bff.usuario.infrastructure.adapters.in.dtos.CreateUserRequest;
import cl.sprint_rocket_ai.ms_bff.usuario.infrastructure.adapters.in.dtos.UserResponse;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;
import software.amazon.awssdk.services.cognitoidentityprovider.CognitoIdentityProviderClient;
import software.amazon.awssdk.services.cognitoidentityprovider.model.*;

@Component
public final class UserCognitoRepository {
    private final CognitoIdentityProviderClient cognitoClient;
    private final CognitoProperties props;

    public UserCognitoRepository(CognitoIdentityProviderClient cognitoClient, CognitoProperties props) {
        this.cognitoClient = cognitoClient;
        this.props = props;
    }

    public Mono<Void> createUser(CreateUserRequest request) {
        return Mono.fromCallable(() ->
                cognitoClient.adminCreateUser(AdminCreateUserRequest.builder()
                        .userPoolId(props.getUserPoolId())
                        .username(request.username())
                        .temporaryPassword(request.passwordTemporal())
                        .userAttributes(
                                AttributeType.builder().name("email").value(request.email()).build(),
                                AttributeType.builder().name("email_verified").value("true").build()
                        )
                        .build()
                )
        ).subscribeOn(Schedulers.boundedElastic()).then();
    }

    public Mono<Void> updateUser(CreateUserRequest request) {
        return Mono.fromRunnable(() ->
                        cognitoClient.adminUpdateUserAttributes(AdminUpdateUserAttributesRequest.builder()
                                .userPoolId(props.getUserPoolId())
                                .username(request.username())
                                .userAttributes(
                                        AttributeType.builder().name("email").value(request.email()).build()
                                )
                                .build())
                )
                .subscribeOn(Schedulers.boundedElastic())
                .then();
    }

    public Mono<Void> deleteUser(String username) {
        return Mono.fromRunnable(() ->
                        cognitoClient.adminDeleteUser(AdminDeleteUserRequest.builder()
                                .userPoolId(props.getUserPoolId())
                                .username(username)
                                .build())
                )
                .subscribeOn(Schedulers.boundedElastic())
                .then();
    }

    public Mono<UserResponse> getUser(String username) {
        return Mono.fromCallable(() ->
                        cognitoClient.adminGetUser(AdminGetUserRequest.builder()
                                .userPoolId(props.getUserPoolId())
                                .username(username)
                                .build())
                )
                .subscribeOn(Schedulers.boundedElastic())
                .map(CognitoUserMapper::toUserResponse);
    }

    public Flux<UserResponse> listUsers() {
        return Mono.fromCallable(() ->
                        cognitoClient.listUsers(ListUsersRequest.builder()
                                .userPoolId(props.getUserPoolId())
                                .build())
                )
                .subscribeOn(Schedulers.boundedElastic())
                .flatMapMany(response -> Flux.fromIterable(response.users()))
                .map(CognitoUserMapper::toUserResponse);
    }
}

