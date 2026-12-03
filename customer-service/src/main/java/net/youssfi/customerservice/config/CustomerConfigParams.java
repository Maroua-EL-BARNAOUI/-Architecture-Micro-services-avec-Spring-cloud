package net.youssfi.customerservice.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

// Regroupe les paramètres propres au profil du service des clients.
@ConfigurationProperties(prefix = "customer.params")
public record CustomerConfigParams(int x, int y) {
}
