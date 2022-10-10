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
    private Long idCorresponsabilidad;            
    private LocalDate fechaInscripcion;       
    private String codigoBeneficiario;     
    private LocalDate fechaUltimaMenstruacion;
    private LocalDate fechaNacimiento;        
    private String nombreCompleto;          
    private Long idEstablecimiento;          
    private String establecimiento;          
    private String tipo;                   
    
    @ElementCollection(targetClass=ControlesBeneficiarioDTO.class)
    private List<ControlesBeneficiarioDTO> controlesBeneficiario;    
    @ElementCollection(targetClass=ControlesObservadosDTO.class)
    private List<ControlesObservadosDTO> controlesObservados;
}
