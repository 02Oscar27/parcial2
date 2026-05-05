package co.edu.usco.pw.consultas_medicas.model;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

/*
 * Esta clase representa la tabla registros_consulta en MySQL.
 * Cada objeto de esta clase representa un paciente que entró o salió del consultorio.
 */
@Entity
@Table(name = "registros_consulta")
@Data
@Schema(description = "Registro de consulta de un paciente en un consultorio")
public class RegistroConsulta {
	 // Llave primaria de la tabla.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //Nombre del paciente
    @Schema(description = "Nombre del paciente", example = "Tatiana Velez")
    @Pattern(regexp = "  ^[\\p{L}áéíóúÁÉÍÓÚñÑ'\\\\-][\\p{L}áéíóúÁÉÍÓÚñÑ'\\\\-\\\\s]*$", message = "El nombre solo debe tener letras")
    @Column(nullable = false, length = 100)
    private String nombrePaciente;
    
    // Motivo consulta 
    @Schema(description = "Motivo consulta, máximo 100 caracteres", example = "Motivo de mi consulta es porque tengo mucho dolor de cabeza")
    @Pattern(regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ0-9\\s.,;:-]{5,100}$", message = "El motivo solo debe tener letras y números")
    @Column(nullable = false, length = 100)
    private String motivoConsulta;

    // Hora de inicio de la consulta.
    @Schema(description = "Hora de inicio de la consulta", example = "8")
    @Column(nullable = false)
    private Integer horaInicio;
    // Hora de finalizacion de la consulta
    @Schema(description = "Hora de finalizacion de la consulta", example = "12")
    private Integer horaFinalizacion;

    // Consultorio asignado.
    @Schema(description = "Ubicación asignada del consultorio", example = "102")
    @Pattern(regexp = "^[1-9]\\d{2}$", message = "La ubicación debe tener formato 102 , 310")
    @Column(nullable = false)
    private String numeroConsultorio;
    /*
     * Relación con la tabla medicos.
     * Muchos registros pueden tener el mismo medico.
     */
    @ManyToOne
    @JoinColumn(name = "medico_id", nullable = false)
    private medicos tipoVehiculo;
}