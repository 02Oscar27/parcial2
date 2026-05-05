package co.edu.usco.pw.consultas_medicas.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "medicos")
@Data
public class medicos {
	/*
	 * Esta clase representa la tabla medicos.
	 * Se usa para cargar el medico desde la base de datos.
	 */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    // Nombre del medico: Oscar Cerquera, Antonio Solis, etc.
    @Column(nullable = false)
    private String nombre;
	
	
}
