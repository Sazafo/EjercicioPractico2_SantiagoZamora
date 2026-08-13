package com.medicare.Santiago.config;

import com.medicare.Santiago.repository.UsuarioRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

@Configuration
public class SecurityConfig {

    private final UsuarioRepository accesoUsuarios;

    public SecurityConfig(UsuarioRepository accesoUsuarios) {
        this.accesoUsuarios = accesoUsuarios;
    }

    @Bean
    public UserDetailsService usuariosSeguridad() {

        return email -> {

            var usuario = accesoUsuarios.findByEmail(email)
                    .orElseThrow(()
                            -> new UsernameNotFoundException(
                            "No existe una cuenta asociada al correo indicado"
                    ));

            if (!Boolean.TRUE.equals(usuario.getActivo())) {
                throw new UsernameNotFoundException(
                        "La cuenta se encuentra inactiva"
                );
            }

            return User.builder()
                    .username(usuario.getEmail())
                    .password(usuario.getPassword())
                    .roles(usuario.getRol().getNombre())
                    .build();
        };
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
                .authorizeHttpRequests(auth -> auth
                // Recursos públicos
                .requestMatchers(
                        "/",
                        "/login",
                        "/registro",
                        "/registro/guardar",
                        "/css/**",
                        "/js/**",
                        "/img/**"
                ).permitAll()
                // Solo administrador
                .requestMatchers(
                        "/usuarios/**",
                        "/roles/**"
                ).hasRole("ADMIN")
                // ADMIN y MEDICO
                .requestMatchers(
                        "/citas/nueva",
                        "/citas/guardar",
                        "/citas/editar/**",
                        "/citas/eliminar/**",
                        "/consultas/**"
                ).hasAnyRole("ADMIN", "MEDICO")
                // Los tres pueden consultar citas
                .requestMatchers(
                        "/citas/listado",
                        "/citas/detalle/**"
                ).hasAnyRole("ADMIN", "MEDICO", "PACIENTE")
                .anyRequest().authenticated()
                )
                .formLogin(form -> form
                .loginPage("/login")
                .usernameParameter("email")
                .passwordParameter("password")
                .successHandler((request, response, authentication) -> {

                    boolean admin = authentication.getAuthorities()
                            .stream()
                            .anyMatch(a
                                    -> a.getAuthority().equals("ROLE_ADMIN"));

                    boolean medico = authentication.getAuthorities()
                            .stream()
                            .anyMatch(a
                                    -> a.getAuthority().equals("ROLE_MEDICO"));

                    if (admin) {
                        response.sendRedirect("/usuarios/listado");

                    } else if (medico) {
                        response.sendRedirect("/citas/listado");

                    } else {
                        response.sendRedirect("/citas/listado");
                    }
                })
                .failureUrl("/login?error")
                .permitAll()
                )
                .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
                .permitAll()
                )
                .exceptionHandling(exception -> exception
                .accessDeniedPage("/acceso-denegado")
                );

        return http.build();
    }
}
