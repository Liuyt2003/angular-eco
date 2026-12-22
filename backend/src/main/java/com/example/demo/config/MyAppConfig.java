package com.example.demo.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Configure cross-origin requests for the application.
 * Allow the frontend to access the backend APIs.
 */
@Configuration
public class MyAppConfig implements WebMvcConfigurer {
    @Value("${allowed.origins}")
    private String[] theAllowedOrigins;

    @Value("${spring.data.rest.base-path}")
    private String basePath;

    /**
     * Allows requests from the configured frontend origins
     * @param cors the CORS registry
     */
    @Override
    public void addCorsMappings(CorsRegistry cors) {
        cors.addMapping(basePath+"/**").allowedOrigins(theAllowedOrigins);

    }
}
