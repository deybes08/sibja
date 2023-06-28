package bo.gob.bja.suppv.services;

import java.util.List;

import bo.gob.bja.suppv.entitiesDtos.BeneficiarioSuppvDTO;
import bo.gob.bja.suppv.entitiesDtos.GestionSuppvDTO;

public interface ISuppvDTOService {

	public List<GestionSuppvDTO> getAllGestionSuppv();
	
	public List<BeneficiarioSuppvDTO> getAllBeneficiarioSuppv(String gestion, String codigo); 
	
    public void updateFormularioSUPPV(Long idformulario, String estado);
}
