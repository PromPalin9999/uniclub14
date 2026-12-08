package com.example.uniclub14.config;

import com.example.uniclub14.filter.CustomTokenFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration configuration = new CorsConfiguration();

        // Cho phép Frontend truy cập
        configuration.setAllowedOrigins(Arrays.asList("http://127.0.0.1:5500", "http://localhost:5500"));

        // Cho phép HTTP Methods
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS"));

        // Cho phép các HTTP Headers
        configuration.setAllowedHeaders(Arrays.asList("Authorization", "Content-Type", "X-Requested-With", "X-Request-ID"));

        // Cho phép expose response headers
        configuration.setExposedHeaders(Arrays.asList("Authorization", "X-Request-ID"));

        // Nếu sử dụng Cookie thì bật true.
        // Nếu chỉ sử dụng JWT Bearer Token thì có thể để false.
        configuration.setAllowCredentials(false);

        // Thời gian cache kết quả preflight (giây)
        configuration.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration("/**", configuration);

        return source;
    }


    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http, CustomTokenFilter customTokenFilter, CorsConfigurationSource corsConfigurationSource) {
        return http.csrf(csrf -> csrf.disable()).cors(cors -> cors.configurationSource(corsConfigurationSource)).authorizeHttpRequests(request -> {
//                    request.requestMatchers("/auth/sign-in").permitAll();
//                    request.requestMatchers(HttpMethod.POST, "/auth/sign-up").permitAll();
            request.requestMatchers("/auth/**").permitAll();
            request.requestMatchers("/error").permitAll();

            request.requestMatchers(HttpMethod.POST, "/products").hasRole("ADMIN");
            request.anyRequest().authenticated();
        }).addFilterBefore(customTokenFilter, UsernamePasswordAuthenticationFilter.class).build();
    }

}
