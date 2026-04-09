package com.spring.boot.resturant.config;


import com.spring.boot.resturant.config.filters.AuthFilter;
import com.spring.boot.resturant.service.impl.provider.CustomAuthProvider;
import org.hibernate.exception.JDBCConnectionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import javax.sql.DataSource;
import java.util.Arrays;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

//    @Bean
//    public UserDetailsManager userDetailsManager (DataSource dataSource){
//        JdbcUserDetailsManager userDetailsManager1 = new JdbcUserDetailsManager(dataSource);
//        return userDetailsManager1;
//    }


//    private final CustomAuthProvider customAuthProvider;
//    public SecurityConfig(CustomAuthProvider customAuthProvider) {
//        this.customAuthProvider = customAuthProvider;
//    }

    private AuthFilter authFilter;

    @Autowired
    public SecurityConfig(AuthFilter authFilter) {
        this.authFilter = authFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        httpSecurity.csrf(httpSecurityCsrfConfigurer -> httpSecurityCsrfConfigurer.disable());
        httpSecurity.cors(Customizer.withDefaults());
        httpSecurity.authorizeHttpRequests(
                api -> api.requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                                                    .requestMatchers( "/auth/**").permitAll()
                                                    .requestMatchers( "/swagger-ui/**").permitAll()
                                                    .requestMatchers( "/v3/**").permitAll()
                                                    .anyRequest().authenticated()
        );
        httpSecurity.addFilterBefore(authFilter, UsernamePasswordAuthenticationFilter.class);

        //httpSecurity.httpBasic(Customizer.withDefaults());
        httpSecurity.httpBasic(AbstractHttpConfigurer::disable);
        return httpSecurity.build();
    }
//
//    @Bean
//    public AuthenticationManager authManager(HttpSecurity http) throws Exception {
//        return http.getSharedObject(AuthenticationManagerBuilder.class)
//                .authenticationProvider(customAuthProvider) // register your provider
//                .build();
//    }

//    @Bean
//    public UserDetailsService userDetailsService()
//    {
//        UserDetails userDetails1 = User.withUsername("Admin").password("{noop}Admin123").roles("ADMIN","USER","MANAGER").build();
//        UserDetails userDetails2 = User.withUsername("Manager").password("{noop}Manager123").roles("MANAGER").build();
//        UserDetails userDetails3 = User.withUsername("User").password("{noop}User123").roles("USER").build();
//        return new InMemoryUserDetailsManager(userDetails1,userDetails2,userDetails3);
//    }

//    @Bean
//    public CorsConfigurationSource corsConfigurationSource(){
//        CorsConfiguration configuration = new CorsConfiguration();
//        configuration.setAllowedOrigins(Arrays.asList("http://localhost:4200"));
//        configuration.setAllowedMethods(Arrays.asList("GET","POST","PUT","DELETE"));
//        configuration.setAllowedHeaders(Arrays.asList("Authorization", "Content-Type"));
//
//        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
//        source.registerCorsConfiguration("/**", configuration);
//
//        return source;
//    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
}
