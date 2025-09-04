package com.example.skillgap_finder.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/employees/register", "/employees/login","/test").permitAll()

                        .requestMatchers(HttpMethod.GET, "/employees").hasRole("HR")
                        .requestMatchers(HttpMethod.POST, "/employees").hasRole("HR")
                        .requestMatchers(HttpMethod.DELETE, "/employees/**").hasRole("HR")
                        .requestMatchers(HttpMethod.POST, "/skills/**").hasRole("HR")
                        .requestMatchers(HttpMethod.DELETE, "/skills/**").hasRole("HR")
                        .requestMatchers(HttpMethod.POST, "/jobroles").hasRole("HR")
                        .requestMatchers(HttpMethod.PUT, "/jobroles/**").hasRole("HR")
                        .requestMatchers(HttpMethod.DELETE, "/jobroles/**").hasRole("HR")
                        .requestMatchers(HttpMethod.GET, "/assessments").hasRole("HR")
                        .requestMatchers(HttpMethod.PUT, "/assessments/**").hasRole("HR")
                        .requestMatchers(HttpMethod.DELETE, "/assessments/**").hasRole("HR")

                        .requestMatchers(HttpMethod.GET, "/employees/{id}").hasAnyRole("CANDIDATE", "HR")
                        .requestMatchers(HttpMethod.PUT, "/employees/{id}").hasAnyRole("CANDIDATE", "HR")
                        .requestMatchers(HttpMethod.GET, "/skills/**").hasAnyRole("CANDIDATE", "HR")
                        .requestMatchers(HttpMethod.GET, "/jobroles/**").hasAnyRole("CANDIDATE", "HR")
                        .requestMatchers(HttpMethod.GET, "/gapreport/**").hasAnyRole("CANDIDATE", "HR")
                        .requestMatchers(HttpMethod.POST, "/assessments/**").hasAnyRole("CANDIDATE", "HR")
                        .requestMatchers(HttpMethod.GET, "/assessments/{id}").hasAnyRole("CANDIDATE", "HR")
                        .requestMatchers(HttpMethod.POST, "/ratings/submit").hasAnyRole("CANDIDATE", "HR")
                        .requestMatchers(HttpMethod.GET, "/ratings/**").hasAnyRole("CANDIDATE", "HR")


                        .anyRequest().authenticated()
                )
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
