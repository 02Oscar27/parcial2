package co.edu.usco.pw.consultas_medicas.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
public class SecurityConfig {
	
	@Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    	 // Se desactiva CSRF para facilitar pruebas en Swagger/Postman.
    	// En un sistema real se recomienda mantener CSRF activo para proteger los formularios.
        http.csrf(csrf -> csrf.disable());

        http.authorizeHttpRequests(auth -> auth
        		// Rutas públicas.
                .requestMatchers("/login", "/sinPermiso").permitAll()
                .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()
                // Ruta general después del login o para volver al inicio.
                .requestMatchers("/inicio").authenticated()
                // Rutas por rol.
                .requestMatchers("/admin/**").hasAuthority("ADMINISTRADOR")
                .requestMatchers("/paciente/**").hasAnyAuthority("PACIENTE", "ADMINISTRADOR")
                .requestMatchers("/medico/**").hasAnyAuthority("MEDICO", "PACIENTE", "ADMINISTRADOR")
                
                // Rutas web del parqueadero.
                .requestMatchers("/consultaMedica/listar")
                .hasAnyAuthority("ADMINISTRADOR", "PACIENTE", "MEDICO")

                .requestMatchers("/consultaMedica/nuevo", "/consultaMedica/guardar")
                .hasAuthority("ADMINISTRADOR")

                .requestMatchers("/consultaMedica/editar/**", "/consultaMedica/actualizar/**")
                .hasAuthority("ADMINISTRADOR")

                .requestMatchers("/consultaMedica/eliminar/**")
                .hasAuthority("ADMINISTRADOR")

                .requestMatchers("/consultaMedica/horaInicio/**")
                .hasAnyAuthority("ADMINISTRADOR", "PACIENTE")

                // Rutas REST para Swagger/Postman.
                .requestMatchers(HttpMethod.GET, "/api/registros/**")
                .hasAnyAuthority("MEDICO", "PACIENTE", "ADMINISTRADOR")

                .requestMatchers(HttpMethod.POST, "/api/registros/**")
                .hasAuthority("ADMINISTRADOR")

                .requestMatchers(HttpMethod.PUT, "/api/registros/**")
                .hasAuthority("ADMINISTRADOR")

                .requestMatchers(HttpMethod.PATCH, "/api/registros/*/ubicacion")
                .hasAnyAuthority("PACIENTE", "ADMINISTRADOR")

                .requestMatchers(HttpMethod.DELETE, "/api/registros/**")
                .hasAuthority("ADMINISTRADOR")
                
                // Cualquier otra ruta necesita iniciar sesión.
                .anyRequest().authenticated()
        );
        // Configuración del login personalizado.
        http.formLogin(form -> form
                .loginPage("/login")
                .successHandler((request, response, authentication) -> {

                    boolean esAdmin = authentication.getAuthorities().stream()
                            .anyMatch(a -> a.getAuthority().equals("ADMINISTRADOR"));

                    boolean esPaciente = authentication.getAuthorities().stream()
                            .anyMatch(a -> a.getAuthority().equals("PACIENTE"));

                    if (esAdmin) {
                        response.sendRedirect("/admin/inicio");
                    } else if (esPaciente) {
                        response.sendRedirect("/paciente/inicio");
                    } else {
                        response.sendRedirect("/medico/inicio");
                    }
                })
                .permitAll()
        );
        // Configuración para cerrar sesión.
        http.logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout")
                .permitAll()
        );
        // Vista personalizada cuando el usuario no tiene permiso.
        http.exceptionHandling(exception -> exception
                .accessDeniedPage("/sinPermiso")
        );

        return http.build();
    }

}
