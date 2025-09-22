package com.rest.api.config;

import com.rest.api.security.CustomAccessDeniedHandler;
import com.rest.api.security.userDetails.CustomUserDetailsService;
import com.rest.api.security.jwt.JwtAuthEntryPoint;
import com.rest.api.security.jwt.JwtAuthenticationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import static org.springframework.security.config.Customizer.withDefaults;

/**
 * Configuration class for Spring Security setup.
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {
    private final JwtAuthEntryPoint authEntryPoint;
    private final CustomUserDetailsService customUserDetailsService;

    /**
     * Constructor to initialize SecurityConfig with necessary dependencies.
     *
     * @param customUserDetailsService CustomUserDetailsService instance for user details retrieval.
     * @param authEntryPoint           JwtAuthEntryPoint instance for handling authentication errors.
     */
    @Autowired
    public SecurityConfig(CustomUserDetailsService customUserDetailsService, JwtAuthEntryPoint authEntryPoint) {
        this.customUserDetailsService = customUserDetailsService;
        this.authEntryPoint = authEntryPoint;
    }

    /**
     * Configures the HTTP security settings for the application.
     *
     * @param http HttpSecurity instance to configure security settings.
     * @return SecurityFilterChain configured with specified security settings.
     * @throws Exception If configuration encounters an error.
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(authorize ->
                    authorize.requestMatchers("/v1/auth/**").permitAll().anyRequest().authenticated()
            )
            .csrf(AbstractHttpConfigurer::disable)
            .sessionManagement(sessionManagementCustomizer ->
                    sessionManagementCustomizer.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            .exceptionHandling(exceptionHandlingCustomizer ->
                    exceptionHandlingCustomizer
                            .authenticationEntryPoint(authEntryPoint)
                            .accessDeniedHandler(accessDeniedHandler())
            )
            .addFilterBefore(jwtAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class)
            .httpBasic(withDefaults());

        return http.build();
    }

    /**
     * Creates an AuthenticationManager bean.
     *
     * @param authenticationConfiguration AuthenticationConfiguration instance to retrieve AuthenticationManager.
     * @return AuthenticationManager bean configured with the provided configuration.
     * @throws Exception If configuration encounters an error.
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    /**
     * Creates an AuthenticationProvider bean for DaoAuthenticationProvider.
     *
     * @return DaoAuthenticationProvider configured with CustomUserDetailsService and PasswordEncoder.
     */
    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider();
        authenticationProvider.setUserDetailsService(customUserDetailsService);
        authenticationProvider.setPasswordEncoder(passwordEncoder());

        return authenticationProvider;
    }

    /**
     * Creates a PasswordEncoder bean for BCryptPasswordEncoder.
     *
     * @return BCryptPasswordEncoder instance for password encoding.
     */
    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Creates a JwtAuthenticationFilter bean.
     *
     * @return JwtAuthenticationFilter instance for JWT token authentication.
     */
    @Bean
    public JwtAuthenticationFilter jwtAuthenticationFilter() {
        return new JwtAuthenticationFilter();
    }

    /**
     * Creates an AccessDeniedHandler bean.
     *
     * @return CustomAccessDeniedHandler instance for handling access denied scenarios.
     */
    @Bean
    public AccessDeniedHandler accessDeniedHandler() {
        return new CustomAccessDeniedHandler();
    }
}
