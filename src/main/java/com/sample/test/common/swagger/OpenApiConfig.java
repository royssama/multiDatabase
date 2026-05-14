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
                        .description("kfc.d / kfc.r 패키지 CRUD 예제. 데이터소스 d·r, 테이블 D_KFC_* / R_KFC_*."));
    }
}
