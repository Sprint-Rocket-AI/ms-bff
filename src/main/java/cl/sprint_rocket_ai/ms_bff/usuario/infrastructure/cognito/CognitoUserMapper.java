package cl.sprint_rocket_ai.ms_bff.usuario.infrastructure.cognito;

import cl.sprint_rocket_ai.ms_bff.usuario.infrastructure.adapters.in.dtos.UserResponse;
import software.amazon.awssdk.services.cognitoidentityprovider.model.AdminGetUserResponse;
import software.amazon.awssdk.services.cognitoidentityprovider.model.AttributeType;
import software.amazon.awssdk.services.cognitoidentityprovider.model.UserType;

import java.util.List;

public final class CognitoUserMapper {
    private CognitoUserMapper() {
    }

    public static UserResponse toUserResponse(AdminGetUserResponse response) {
        return new UserResponse(
                response.username(),
                findEmail(response.userAttributes()),
                response.enabled(),
                response.userStatusAsString()
        );
    }

    public static UserResponse toUserResponse(UserType response) {
        return new UserResponse(
                response.username(),
                findEmail(response.attributes()),
                response.enabled(),
                response.userStatusAsString()
        );
    }

    private static String findEmail(List<AttributeType> attributes) {
        return attributes.stream()
                .filter(attribute -> "email".equals(attribute.name()))
                .map(AttributeType::value)
                .findFirst()
                .orElse(null);
    }
}

