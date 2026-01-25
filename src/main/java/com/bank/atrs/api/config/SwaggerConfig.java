package com.bank.atrs.api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI atrsOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("ATRS Banking API")
                        .description("Adaptive Transaction Risk Scoring Engine")
                        .version("1.0"));
    }
}
