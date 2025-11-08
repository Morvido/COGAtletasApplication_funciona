package org.cog.atletas.cogatletasapi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("COG Atletas API")  //Nombre principal que nos da SpringBoot
                        .version("1.0.0") // La versión en la que trabajaremos la API
                        .description("API para la gestión y monitoreo de atletas de alto rendimiento del Comité Olímpico Guatemalteco")); //Una pequeña descripción que veremos al ejecutar la API
    }
}
