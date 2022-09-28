package bo.gob.bja.pbjaGerencial.services;

import java.util.List;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.ControlesBeneficiarioDTO;
import bo.gob.bja.pbjaGerencial.entitiesSecondary.ControlesObservadosDTO;
import bo.gob.bja.pbjaGerencial.entitiesSecondary.CorresponsabilidadesBeneficiarioDTO;

public interface ISeguimientoBeneficiarioService {
    
	public List<CorresponsabilidadesBeneficiarioDTO> findAllCorresponsabilidadBeneficiario(Long idbeneficiario);
	
	public List<ControlesBeneficiarioDTO> findAllControlesActivadosPagadosAbono(Long idcorresponsabilidad);
    
	public List<ControlesObservadosDTO> findAllControlesObservadosAbono(Long idcorresponsabilidad);
}
