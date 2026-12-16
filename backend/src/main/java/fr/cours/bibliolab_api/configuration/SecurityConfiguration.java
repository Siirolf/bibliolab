package fr.cours.bibliolab_api.configuration;
 
import java.util.List;
 
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.header.writers.XXssProtectionHeaderWriter;
import org.springframework.web.cors.CorsConfiguration;
 
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
 
@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfiguration {
 
    @Bean
    protected SecurityFilterChain filterChain(final HttpSecurity http) {
        try {
            return http
                    // API sans état (pas de cookie de session) : la protection CSRF ne s'applique pas
                    .csrf(AbstractHttpConfigurer::disable)
                    .headers(headers -> headers
                            .xssProtection(xss -> xss.headerValue(XXssProtectionHeaderWriter.HeaderValue.ENABLED_MODE_BLOCK))
                            .contentSecurityPolicy(csp -> csp.policyDirectives("script-src 'self'")))
                    .cors(cors -> cors.configurationSource(request -> {
                        CorsConfiguration configuration = new CorsConfiguration();
                        configuration.setAllowedOrigins(List.of("*"));
                        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
                        configuration.setAllowedHeaders(List.of("Content-Type", "Content-Length", "Accept",
                                "Authorization", "Origin", "Referer", "User-Agent"));
                        configuration.setExposedHeaders(List.of("Error"));
                        return configuration;
                    }))
                    // Version de départ : toutes les routes sont publiques (sujet, étape E)
                    .authorizeHttpRequests(authorize -> authorize.anyRequest().permitAll())
                    .exceptionHandling(eh -> eh.authenticationEntryPoint(
                            (HttpServletRequest req, HttpServletResponse res, AuthenticationException ex) ->
                                    res.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Error: Unauthorized")))
                    .build();
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e) {
            throw new IllegalStateException("Unable to build security filter chain", e);
        }
    }
}