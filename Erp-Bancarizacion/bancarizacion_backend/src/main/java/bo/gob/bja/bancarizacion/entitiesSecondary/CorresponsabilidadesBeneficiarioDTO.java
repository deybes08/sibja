package bo.gob.bja.bancarizacion.entitiesSecondary;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.ElementCollection;
import javax.persistence.Entity;
import javax.persistence.Id;

import lombok.Data;

@Data
@Entity
public class CorresponsabilidadesBeneficiarioDTO implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id  
    @Column(name = "Id")
    private Long id;                     
    @Column(name = "FechaInscripcion")
    private LocalDate fechaInscripcion;       
    @Column(name = "CodigoBeneficiario")
    private String codigoBeneficiario;     
    @Column(name = "FechaUltimaMenstruacion")
    private LocalDate fechaUltimaMenstruacion;
    @Column(name = "FechaUltimoParto")
    private LocalDate fechaUltimoParto;       
    @Column(name = "FechaSalidaPrograma")
    private LocalDate fechaSalidaPrograma;    
    @Column(name = "NumeroEmbarazo")
    private Integer numeroEmbarazo;         
    private String tipo;                   
    
    @ElementCollection(targetClass=ControlesBeneficiarioDTO.class)
    private List<ControlesBeneficiarioDTO> controlesActivados;    
    @ElementCollection(targetClass=ControlesBeneficiarioDTO.class)
    private List<ControlesBeneficiarioDTO> controlesPagados;    
    @ElementCollection(targetClass=ControlesObservadosDTO.class)
    private List<ControlesObservadosDTO> controlesObservados;
}
