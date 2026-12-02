package net.youssfi.gatewayservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.ReactiveDiscoveryClient;
import org.springframework.cloud.gateway.discovery.DiscoveryClientRouteDefinitionLocator;
import org.springframework.cloud.gateway.discovery.DiscoveryLocatorProperties;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GatewayServiceApplication {

    public static void main(String[] args) {
        // Démarre la passerelle réactive Spring Cloud Gateway.
        SpringApplication.run(GatewayServiceApplication.class, args);
    }

    // Exemple de routes déclarées manuellement en Java avec Eureka.
    //@Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("r1", p -> p.path("/customers/**")
                        .uri("lb://CUSTOMER-SERVICE"))
                .route("r2", p -> p.path("/products/**")
                        .uri("lb://INVENTORY-SERVICE"))
                .build();
    }

    // Génère les routes à partir des services découverts dans Eureka.
    @Bean
    public DiscoveryClientRouteDefinitionLocator dynamicRoutes(
            ReactiveDiscoveryClient rdc, DiscoveryLocatorProperties dlp
    ) {
        return new DiscoveryClientRouteDefinitionLocator(rdc, dlp);
    }
}
