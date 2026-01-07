package com.example.springSecurity.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity // Activa Spring Security en la aplicación
public class SecurityConfig {

    /**
     * SecurityFilterChain:
     * --------------------
     * Es el CORAZÓN de Spring Security.
     *
     * Spring Security crea una cadena de filtros que intercepta
     * TODAS las requests HTTP antes de llegar a los controllers.
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                /**
                 * CSRF (Cross Site Request Forgery)
                 * --------------------------------
                 * Se desactiva porque:
                 * - Estamos creando una API REST
                 * - No usamos formularios ni sesiones
                 * - Usamos autenticación stateless (Basic Auth)
                 */
                .csrf(csrf -> csrf.disable())

                /**
                 * Reglas de autorización
                 * ----------------------
                 * Aquí definimos QUÉ endpoints están protegidos
                 * y CUÁLES son públicos
                 */
                .authorizeHttpRequests(auth -> auth

                        // Endpoint público (no requiere autenticación)
                        .requestMatchers("/api/public").permitAll()
                        .requestMatchers("/api").permitAll()
                        .requestMatchers("/h2-console/**").permitAll()

                        // Cualquier otro endpoint requiere login
                        .anyRequest().authenticated()
                )

                // Permite iframes (H2 usa frames)
                .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()))

                /**
                 * Autenticación HTTP Basic
                 * ------------------------
                 * - Usa el header Authorization
                 * - Formato: Basic base64(user:password)
                 * - Spring Security valida usuario y password automáticamente
                 */
                .httpBasic(Customizer.withDefaults());

        /**
         * Construye y devuelve la cadena de filtros
         * que Spring Security usará en cada request
         */
        return http.build();
    }

    /**
     * PasswordEncoder
     * ---------------
     * Define cómo se:
     * - Encriptan las passwords al guardarlas
     * - Comparan las passwords al autenticar
     *
     * BCrypt:
     * - Seguro
     * - Usa salt
     * - Recomendado por Spring Security
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}

