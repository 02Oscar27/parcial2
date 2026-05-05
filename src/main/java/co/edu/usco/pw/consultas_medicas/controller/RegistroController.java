package co.edu.usco.pw.consultas_medicas.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import co.edu.usco.pw.consultas_medicas.model.RegistroConsulta;
import co.edu.usco.pw.consultas_medicas.repository.MedicosRepository;
import co.edu.usco.pw.consultas_medicas.service.RegistroConsultaService;
import jakarta.validation.Valid;


@Controller
@RequestMapping("/consultaMedica")
public class RegistroController {
	
	
	
	private final RegistroConsultaService registroService;
    private final MedicosRepository medicosRepository;

    public RegistroController(RegistroConsultaService registroService,
    		MedicosRepository medicosRepository) {
        this.registroService = registroService;
        this.medicosRepository = medicosRepository;
    }
 // Muestra la lista de registros de la consulta.
    @GetMapping("/listar")
    public String listar(Model model, Authentication authentication) {

        boolean esAdmin = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ADMINISTRADOR"));

        boolean esPaciente = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("PACIENTE"));

        model.addAttribute("registros", registroService.listar());
        model.addAttribute("esAdmin", esAdmin);
        model.addAttribute("esPaciente", esPaciente);

        return "listar";
    }
 // Muestra el formulario para crear un nuevo registro.
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("registro", new RegistroConsulta());
        model.addAttribute("tipos", medicosRepository.findAll());
        return "formulario";
    }
 // Guarda el registro enviado desde el formulario.
    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("registro") RegistroConsulta registro,
                          BindingResult result,
                          Model model) {

        if (result.hasErrors()) {
            model.addAttribute("tipos", medicosRepository.findAll());
            return "formulario";
        }

        registro.setMotivoConsulta(registro.getMotivoConsulta().toUpperCase());
        registro.setNumeroConsultorio(registro.getNumeroConsultorio().toUpperCase());

        registroService.guardar(registro);
        return "redirect:/consultaMedica/listar";
    }
    // Muestra el formulario para editar un registro existente.
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        RegistroConsulta registro = registroService.buscarPorId(id).orElseThrow();
        model.addAttribute("registro", registro);
        model.addAttribute("tipos", medicosRepository.findAll());
        return "formulario";
    }
    // Actualiza un registro existente.
    @PostMapping("/actualizar/{id}")
    public String actualizar(@PathVariable Long id,
                             @Valid @ModelAttribute("registro") RegistroConsulta registro,
                             BindingResult result,
                             Model model) {

        if (result.hasErrors()) {
            model.addAttribute("tipos", medicosRepository.findAll());
            return "formulario";
        }

        

        registro.setMotivoConsulta(registro.getMotivoConsulta().toUpperCase());
        registro.setNumeroConsultorio(registro.getNumeroConsultorio().toUpperCase());
      

        registroService.actualizar(id, registro);
        return "redirect:/consultaMedica/listar";
    }
 // Elimina un registro.
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        registroService.eliminar(id);
        return "redirect:/consultaMedica/listar";
    }
    // Muestra el formulario para cambiar solo el horario de inicio.
    @GetMapping("/actualizarHoraInicio/{id}")
    public String formularioHoraInicio(@PathVariable Long id, Model model) {
        RegistroConsulta registro = registroService.buscarPorId(id).orElseThrow();
        model.addAttribute("registro", registro);
        return "actualizarHorainicio";
    }
    // Guarda la nueva hora inicio.
    @PostMapping("/horaInicio/{id}")
    public String actualizarHoraInicio(@PathVariable Long id, @RequestParam String horaInicio) {
        registroService.actualizarHoraInicio(id, horaInicio);
        return "redirect:/consultaMedica/listar";
    }
    
    // Muestra el formulario para cambiar solo el horario de finalizacion.
    @GetMapping("/actualizarHoraFinalizacion/{id}")
    public String formularioHoraFinalizacion(@PathVariable Long id, Model model) {
        RegistroConsulta registro = registroService.buscarPorId(id).orElseThrow();
        model.addAttribute("registro", registro);
        return "actualizarHoraFinalizacion";
    }
    // Guarda la nueva hora finalizacion.
    @PostMapping("/horaFinalizacion/{id}")
    public String actualizarHoraFinalizacion(@PathVariable Long id, @RequestParam String horaFinalizacion) {
        registroService.actualizarHoraFinalizacion(id, horaFinalizacion);
        return "redirect:/consultaMedica/listar";
    }

}
