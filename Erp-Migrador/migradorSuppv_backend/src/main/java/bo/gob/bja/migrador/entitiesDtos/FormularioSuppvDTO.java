package bo.gob.bja.migrador.entitiesDtos;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.ElementCollection;
import javax.persistence.Id;
import javax.persistence.PrePersist;

import lombok.Data;

@Data
public class FormularioSuppvDTO implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	private Long idSuppv;
	@Column(name = "NroFormulario")
	private String nroFormulario; 
	@Column(name = "NroEmbarazo")
	private Integer nroEmbarazo; 
	@Column(name = "FUM")
	private LocalDate fum;
	private String centroSalud; 
	private String medico; 
	private String verificado;
	
   @ElementCollection(targetClass=DetalleFormularioSuppvDTO.class)
	private List<DetalleFormularioSuppvDTO> detalleFormulario;	
   
   @PrePersist
   public void prePersist() {
	   detalleFormulario = new ArrayList<>();
   }
	
}
