package com.teste.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.http.HttpMethod;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                // Páginas e arquivos que qualquer cliente pode acessar.
                .requestMatchers("/", "/index", "/about", "/candy", "/order", "/contact",
                        "/styles.css", "/script.js", "/imagem/**", "/login").permitAll()
                // O catálogo pode ser consultado pelo site público, mas só a administração o altera.
                .requestMatchers(HttpMethod.GET, "/api/doces", "/api/doces/**").permitAll()
                // Um cliente pode enviar um pedido; sua consulta e manutenção ficam na administração.
                .requestMatchers(HttpMethod.POST, "/api/orders").permitAll()
                .requestMatchers("/admin/**", "/api/orders/**", "/api/ingredientes/**", "/api/doces/**")
                    .hasAnyAuthority("ADMIN", "ROLE_ADMIN")
                .anyRequest().denyAll()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/admin", true)
                .permitAll()
            )
            .logout(logout -> logout.logoutSuccessUrl("/index"));
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
