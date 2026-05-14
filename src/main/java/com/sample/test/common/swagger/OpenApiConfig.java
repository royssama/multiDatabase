package com.sample.test.common.swagger;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI kfcOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("KFC Multi Database API")
                        .version("v1")
                        .description("Module a and b CRUD examples with separated Oracle data sources."));
    }
}
