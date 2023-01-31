package bo.gob.bja.pbjaGerencial.entitiesDtos;

import java.io.Serializable;
import java.util.List;

import javax.persistence.ElementCollection;
import javax.persistence.Id;

import lombok.Data;

@Data
public class CorresponsabilidadesBeneficiarioExtDTO  implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id  
    private Long idCorresponsabilidad;       
    private String nombreCompleto;    
    private String tipo;     
    
    @ElementCollection(targetClass=ControlesBeneficiarioExtDTO.class)
    private List<ControlesBeneficiarioExtDTO> controlesBeneficiarioExt;    
}
