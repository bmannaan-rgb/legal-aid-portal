package com.legalaid.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Serves the standalone frontend files from Spring Boot on port 8080 as well,
 * so users can access the portal at http://localhost:8080/ directly or via a
 * separate frontend dev server (e.g., port 5500) using CORS.
 */
@Configuration
public class WebStaticConfig implements WebMvcConfigurer {

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/").setViewName("forward:/index.html");
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler(
                        "/index.html",
                        "/rights.html",
                        "/legal-aid.html",
                        "/resources.html",
                        "/faq.html")
                .addResourceLocations("file:../frontend/", "file:frontend/");

        registry.addResourceHandler("/css/**")
                .addResourceLocations("file:../frontend/css/", "file:frontend/css/");

        registry.addResourceHandler("/js/**")
                .addResourceLocations("file:../frontend/js/", "file:frontend/js/");

        registry.addResourceHandler("/assets/**")
                .addResourceLocations("file:../frontend/assets/", "file:frontend/assets/");
    }
}
