package com.spring.boot.resturant.config.filters;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
public class GlobalCorsConfig {

    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();

        // Allow your frontend domain (adjust as needed)
        config.addAllowedOrigin("http://localhost:4200");
        // If you want to test quickly, you can use "*" temporarily
        // config.addAllowedOriginPattern("*");

        // Allow credentials (cookies, authorization headers)
        config.setAllowCredentials(true);

        // Allow common headers
//        config.addAllowedHeader("Content-Type");
//        config.addAllowedHeader("Authorization");
//        config.addAllowedHeader("Accept");
          config.addAllowedHeader("*");

        // Allow HTTP methods
//        config.addAllowedMethod("GET");
//        config.addAllowedMethod("POST");
//        config.addAllowedMethod("PUT");
//        config.addAllowedMethod("DELETE");
//        config.addAllowedMethod("OPTIONS");
          config.addAllowedMethod("*");

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);

        return new CorsFilter(source);
    }
}
