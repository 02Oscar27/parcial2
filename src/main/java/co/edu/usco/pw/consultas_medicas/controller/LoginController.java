package co.edu.usco.pw.consultas_medicas.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;




/* Este controlador se encarga de mostrar las vistas principales del sistema:
	 * - Login personalizado
	 * - Página de administrador
	 * - Página de medico
	 * - Página de paciente
	 * - Vista de "sin permiso"
	 */
@Controller
public class LoginController {
	
	
	 // Muestra el formulario de inicio de sesión personalizado.
    @GetMapping("/login")
    public String login() {
        return "login";  // Busca el archivo templates/login.html
    }
    // Muestra la página cuando un usuario intenta entrar a una ruta sin permiso.
    @GetMapping("/sinPermiso")
    public String sinPermiso() {
        return "sinPermiso";  // Busca templates/sinPermiso.html
    }
   
    @GetMapping("/inicio")
    public String inicio(Authentication authentication) {

        boolean esAdmin = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ADMINISTRADOR"));

        boolean esPaciente = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("PACIENTE"));

        if (esAdmin) {
            return "redirect:/admin/inicio";
        } else if (esPaciente) {
            return "redirect:/paciente/inicio";
        } else {
            return "redirect:/medico/inicio";
        }
    }
    // Página principal del administrador.
    @GetMapping("/admin/inicio")
    public String adminInicio() {
        return "adminInicio"; // Busca templates/adminInicio.html
    }
    // Página principal del acomodador.
    @GetMapping("/paciente/inicio")
    public String pacienteInicio() {
        return "pacienteInicio";
    }
    // Página principal del cliente.
    @GetMapping("/medico/inicio")
    public String medicoInicio() {
        return "medicoInicio";
    }

}
