package cl.sprint_rocket_ai.ms_bff.commons.microservices;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class DevMentorMS {

    private final WebClient webClient;

    public DevMentorMS(WebClient.Builder webClientBuilder,
                       @Value("${apps.ms-dev-mentor.base-url}") String baseUrl) {
        this.webClient = webClientBuilder.baseUrl(baseUrl).build();
    }

    public Mono<String> llamarEndpointSalud() {
        return this.webClient
                .get()
                .uri("/get")
                .retrieve()
                .bodyToMono(String.class);
    }
}

