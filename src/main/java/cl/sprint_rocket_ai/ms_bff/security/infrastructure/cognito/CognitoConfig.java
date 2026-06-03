package cl.sprint_rocket_ai.ms_bff.security.infrastructure.cognito;

import cl.sprint_rocket_ai.ms_bff.commons.config.CognitoProperties;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider;
import software.amazon.awssdk.auth.credentials.ProfileCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.cognitoidentityprovider.CognitoIdentityProviderClient;
import software.amazon.awssdk.services.cognitoidentityprovider.CognitoIdentityProviderClientBuilder;

@Configuration
public class CognitoConfig {

    @Value("${aws.profile:}")
    private String awsProfile;

    @Bean
    public CognitoIdentityProviderClient cognitoClient(CognitoProperties cognitoProperties) {
        CognitoIdentityProviderClientBuilder builder = CognitoIdentityProviderClient.builder()
                                                    .region(Region.of(cognitoProperties.getRegion()));

        if (awsProfile != null && !awsProfile.isBlank()) {
            builder.credentialsProvider(ProfileCredentialsProvider.builder()
                    .profileName(awsProfile)
                    .build());
        } else {
            builder.credentialsProvider(DefaultCredentialsProvider.builder().build());
        }

        return builder.build();
    }
}

