package com.tekpyramid.movie.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfiguration {


        @Bean
        public OpenAPI mySwagger() {
            OpenAPI info = new OpenAPI()
                    .info(new Info().title("Movie management system").version("1.0")
                            .description("API documentation for Movie application"));
            return info;
        }
}
