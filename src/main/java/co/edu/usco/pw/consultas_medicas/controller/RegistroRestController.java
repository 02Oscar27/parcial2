package co.edu.usco.pw.consultas_medicas.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import co.edu.usco.pw.consultas_medicas.model.RegistroConsulta;
import co.edu.usco.pw.consultas_medicas.service.RegistroConsultaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;



	

@RestController
@RequestMapping("/api/registros")
@Tag(name = "Registros Consultas", description = "Sevicio para solicitar una consulta medica ")
public class RegistroRestController {

    private final RegistroConsultaService registroService;

    public RegistroRestController(RegistroConsultaService registroService) {
        this.registroService = registroService;
    }

    @GetMapping
    @Operation(summary = "Listar registros", description = "Permite visualizar todas las consultas medicas")
    public List<RegistroConsulta> listar() {
        return registroService.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar registro por ID", description = "Consulta un registro específico de las consultas")
    public ResponseEntity<RegistroConsulta> buscarPorId(@PathVariable Long id) {
        return registroService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Crear registro", description = "Permite registrar la hora inicio de la consulta")
    public RegistroConsulta crear(@RequestBody RegistroConsulta registro) {
        return registroService.guardar(registro);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar registro", description = "Permite modificar la información completa de un registro")
    public ResponseEntity<RegistroConsulta> actualizar(
            @PathVariable Long id,
            @RequestBody RegistroConsulta registro) {

        if (registroService.buscarPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(registroService.actualizarHoraInicio(id, registro));
    }

    @PatchMapping("/{id}/ubicacion")
    @Operation(summary = "Actualizar ubicación", description = "Permite al paciente  actualizar únicamente la hora de inicio")
    public ResponseEntity<RegistroConsulta> actualizarHoraInicio(
            @PathVariable Long id,
            @RequestParam String horaInicio) {

        if (registroService.buscarPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(registroService.actualizarHoraInicio(id, horaInicio));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar registro", description = "Permite eliminar un registro ")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        if (registroService.buscarPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        registroService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
