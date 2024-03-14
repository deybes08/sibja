package bo.gob.bja.suppv.entitiesDtos;

import java.io.Serializable;

import lombok.Data;

@Data
public class FormularioDTO implements Serializable{

	private Long idPersona;
    private String nroDocumento;
	private String numeroFormularioSuppv; 
	private Integer numeroEmbarazo; 
	private Long idSuppv; 

	
}