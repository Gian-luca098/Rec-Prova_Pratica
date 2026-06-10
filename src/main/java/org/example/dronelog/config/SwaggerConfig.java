package org.example.dronelog.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        // TODO: deixar a documentação compatível com o tema da API.
        return new OpenAPI()
                .info(new Info()
                        .title(" controle de operações com drones em campo")
                        .version("1.0")
                        .description(" controle de operações com drones em campo se estao em missoes ou se ha pilotos ativos "));
    }
}
