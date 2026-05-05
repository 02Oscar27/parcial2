package co.edu.usco.pw.consultas_medicas.service;

import java.util.List;
import java.util.Optional;

import co.edu.usco.pw.consultas_medicas.model.RegistroConsulta;
import co.edu.usco.pw.consultas_medicas.repository.RegistroConsultaRepository;


public class RegistroConsultaService {

	private final RegistroConsultaRepository registroRepository;
    
	 // Inyección del repositorio mediante constructor.
	    public RegistroConsultaService(RegistroConsultaRepository registroRepository) {
	        this.registroRepository = registroRepository;
	    }
	    // Lista todos las consultas.
	    public List<RegistroConsulta> listar() {
	        return registroRepository.findAll();
	    }
	    // Busca un registro por su ID.
	    public Optional<RegistroConsulta> buscarPorId(Long id) {
	        return registroRepository.findById(id);
	    }
	    // Guarda un nuevo registro o actualiza uno existente.
	    public RegistroConsulta guardar(RegistroConsulta registro) {
	        return registroRepository.save(registro);
	    }
	    // Actualiza todos los datos de un registro.
	    public RegistroConsulta actualizar(Long id, RegistroConsulta detalles) {
	        RegistroConsulta registro = registroRepository.findById(id).orElseThrow();

	        registro.setNombrePaciente(detalles.getNombrePaciente());
	        registro.setHoraInicio(detalles.getHoraInicio());
	        registro.setHoraFinalizacion(detalles.getHoraFinalizacion());
	        registro.setMotivoConsulta(detalles.getMotivoConsulta());
	        registro.setNumeroConsultorio(detalles.getNumeroConsultorio());
	        registro.setMedicos(detalles.getMedicos());

	        return registroRepository.save(registro);
	    }
	    //  Esta función la usa el paciente.
	    public RegistroConsulta actualizarHoraInicio(Long id, String horaInicio) {
	        RegistroConsulta registro = registroRepository.findById(id).orElseThrow();
	        registro.setHoraInicio(horaInicio);
	        return registroRepository.save(registro);
	    }
	    // Elimina un registro por ID.
	    public void eliminar(Long id) {
	        registroRepository.deleteById(id);
	    }

}
