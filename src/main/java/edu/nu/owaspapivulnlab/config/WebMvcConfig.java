package edu.nu.owaspapivulnlab.config;

import edu.nu.owaspapivulnlab.service.RateLimitService;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {
    private final RateLimitService rateLimitService;

    public WebMvcConfig(RateLimitService rateLimitService) {
        this.rateLimitService = rateLimitService;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new RateLimitInterceptor(rateLimitService))
            .addPathPatterns(
                "/api/auth/login",           // Login attempts
                "/api/auth/signup",          // Account creation
                "/api/accounts/*/transfer",  // Money transfers
                "/api/admin/**"             // Admin endpoints
            );
    }
}