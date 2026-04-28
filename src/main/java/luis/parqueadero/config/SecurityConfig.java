package luis.parqueadero.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)  {
        http
                // Deshabilitamos CSRF para facilitar las pruebas en el parcial con Swagger/Postman
                .csrf(AbstractHttpConfigurer::disable)

                .authorizeHttpRequests(auth -> auth
                        // 1. Rutas públicas (Recursos estáticos y acceso inicial)
                        .requestMatchers("/css/**", "/js/**", "/images/**", "/login", "/registro", "/error").permitAll()

                        // 2. Swagger (Documentación obligatoria en el PDF)
                        // Es vital que estas rutas estén antes del anyRequest().authenticated()
                        .requestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html", "/webjars/**").permitAll()

                        // 3. Restricción por Roles estricta
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .requestMatchers("/acomodador/**").hasRole("ACOMODADOR")
                        .requestMatchers("/cliente/**").hasRole("CLIENTE")

                        // Cualquier otra ruta requiere estar logueado
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/home", true) // Redirige al controlador que creamos antes
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                        .permitAll()
                )
                .exceptionHandling(ex -> ex
                        .accessDeniedPage("/403") // La vista informativa que pide el PDF
                );

        return http.build();
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}