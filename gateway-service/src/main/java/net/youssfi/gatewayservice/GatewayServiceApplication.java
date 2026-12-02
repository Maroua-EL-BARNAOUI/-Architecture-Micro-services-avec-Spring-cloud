package net.youssfi.gatewayservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GatewayServiceApplication {

    public static void main(String[] args) {
        // Démarre la passerelle réactive Spring Cloud Gateway.
        SpringApplication.run(GatewayServiceApplication.class, args);
    }
}
