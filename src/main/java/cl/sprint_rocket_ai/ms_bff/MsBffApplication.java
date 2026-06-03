package cl.sprint_rocket_ai.ms_bff;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class MsBffApplication {

    static void main(String[] args) {
        SpringApplication.run(MsBffApplication.class, args);
    }

}
