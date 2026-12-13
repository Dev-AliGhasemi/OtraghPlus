package ir.mrmoshkel.bootstrap.security;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
@ComponentScan("ir.mrmoshkel.common.infrastructure.persistence")
@EnableJpaRepositories(basePackages = "ir.mrmoshkel.common.infrastructure.persistence.repo")
@EntityScan(
        basePackages = "ir.mrmoshkel.common.infrastructure.persistence.entity"
)
public class SecurityConfig {

    private final OtraghAuthenticationProvider authenticationProvider;

    @Bean
    SecurityFilterChain securityFilterChain(
            HttpSecurity http) {

        return http
                .csrf(AbstractHttpConfigurer::disable)
                .authenticationProvider(authenticationProvider)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/public/**").permitAll()
                        .anyRequest().authenticated()
                )
                .httpBasic(Customizer.withDefaults())
                .formLogin(Customizer.withDefaults())
                .build();
    }
}