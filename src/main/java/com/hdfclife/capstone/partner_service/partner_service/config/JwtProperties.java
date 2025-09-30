package com.hdfclife.capstone.partner_service.partner_service.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "jwt")
public class JwtProperties {
    private String secret;

    // Getter and Setter are required
    public String getSecret() { return secret; }
    public void setSecret(String secret) { this.secret = secret; }
}