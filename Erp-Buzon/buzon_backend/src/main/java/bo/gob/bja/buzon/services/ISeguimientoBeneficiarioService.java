package bo.gob.bja.buzon.services;

import java.util.List;

import bo.gob.bja.buzon.entitiesSecondary.ControlesBeneficiarioDTO;
import bo.gob.bja.buzon.entitiesSecondary.ControlesObservadosDTO;
import bo.gob.bja.buzon.entitiesSecondary.CorresponsabilidadesBeneficiarioDTO;

public interface ISeguimientoBeneficiarioService {
    
	public List<CorresponsabilidadesBeneficiarioDTO> findAllCorresponsabilidadBeneficiario(Long idbeneficiario);
	
	public List<ControlesBeneficiarioDTO> findAllControlesActivadosAbono(Long idcorresponsabilidad);
    
	public List<ControlesBeneficiarioDTO> findAllControlesPagadosAbono(Long idcorresponsabilidad);
    
	public List<ControlesObservadosDTO> findAllControlesObservadosAbono(Long idcorresponsabilidad);
}
