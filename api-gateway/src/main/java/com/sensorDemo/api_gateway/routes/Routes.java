package com.sensorDemo.api_gateway.routes;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Routes {

    @Bean
    public RouteLocator customRoutes(RouteLocatorBuilder builder) {
        return builder.routes()

                .route("sensor-data-processor", r -> r
                        .path("/api/processor/**")
                        .uri("lb://sensor-data-processor"))
                .route("alert-service", r->r
                        .path("/alert/**")
                        .uri("lb://alert-service"))

                .build();
    }
}
