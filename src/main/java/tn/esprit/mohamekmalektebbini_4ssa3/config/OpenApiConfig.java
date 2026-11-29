package tn.esprit.mohamekmalektebbini_4ssa3.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI autoLocOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("AutoLoc API")
                        .description("Gestion de location de véhicules - 4SSA3")
                        .version("1.0")
                        .contact(new Contact()
                                .name("Mohamed Malek Tebbini")));
    }
}