package unsa.sistemas.apigateway.Config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
public class GatewayConfig {
    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("identity-service", r -> r
                        .path("/auth/**")
                        .filters(f -> f.stripPrefix(1).filter((exchange, chain) -> chain.filter(exchange)))
                        .uri("lb://IDENTITY-SERVICE")
                )
                .route("tenant-service", r -> r
                        .path("/tenant/**")
                        .filters(f -> f.stripPrefix(1).filter((exchange, chain) -> chain.filter(exchange)))
                        .uri("lb://TENANT-SERVICE")
                )
                .route("inventory-service", r -> r
                        .path("/inventory/**")
                        .filters(f -> f.stripPrefix(1).filter((exchange, chain) -> chain.filter(exchange)))
                        .uri("lb://INVENTORY-SERVICE")
                )
                .route("lead-service", r -> r
                        .path("/lead/**")
                        .filters(f -> f.stripPrefix(1).filter((exchange, chain) -> chain.filter(exchange)))
                        .uri("lb://LEAD-SERVICE")
                )
                .route("aiservice", r -> r
                        .path("/ai/**")
                        .filters(f -> f.stripPrefix(1).filter((exchange, chain) -> chain.filter(exchange)))
                        .uri("lb://AI-SERVICE")
                )

                .build();
    }
}