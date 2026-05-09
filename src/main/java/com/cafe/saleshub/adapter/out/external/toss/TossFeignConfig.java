package com.cafe.saleshub.adapter.out.external.toss;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TossFeignConfig {

    @Value("${toss.pos.api.api-key}")
    private String apiKey;

    @Bean
    public RequestInterceptor tossBearerTokenInterceptor() {
        return new RequestInterceptor() {
            @Override
            public void apply(RequestTemplate template) {
                template.header("Authorization", "Bearer " + apiKey);
            }
        };
    }

}
