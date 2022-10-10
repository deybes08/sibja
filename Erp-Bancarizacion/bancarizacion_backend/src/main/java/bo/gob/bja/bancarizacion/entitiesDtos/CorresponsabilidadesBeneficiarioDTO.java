package bo.gob.bja.bancarizacion.entitiesDtos;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.ElementCollection;
import javax.persistence.Id;

import lombok.Data;

@Data
public class CorresponsabilidadesBeneficiarioDTO implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id  
    @Column(name = "idCorresponsabilidad")
    private Long idCorresponsabilidad;                     
    @Column(name = "FechaInscripcion")
    private LocalDate fechaInscripcion;       
    @Column(name = "CodigoBeneficiario")
    private String codigoBeneficiario;     
    @Column(name = "FechaUltimaMenstruacion")
    private LocalDate fechaUltimaMenstruacion;
    @Column(name = "FechaNacimiento")
    private LocalDate fechaNacimiento;        
    @Column(name = "NombreCompleto")
    private String nombreCompleto;          
    @Column(name = "IdEstablecimiento")
    private Long idEstablecimiento;          
    @Column(name = "Establecimiento")
    private String establecimiento;          
    private String tipo;                   
    
    @ElementCollection(targetClass=ControlesBeneficiarioDTO.class)
    private List<ControlesBeneficiarioDTO> controlesBeneficiario;    
    @ElementCollection(targetClass=ControlesObservadosDTO.class)
    private List<ControlesObservadosDTO> controlesObservados;
}
