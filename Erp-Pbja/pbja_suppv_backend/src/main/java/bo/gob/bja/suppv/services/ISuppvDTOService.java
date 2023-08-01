package bo.gob.bja.suppv.services;

import java.util.List;

import bo.gob.bja.suppv.entitiesDtos.BeneficiarioSuppvDTO;
import bo.gob.bja.suppv.entitiesDtos.DetalleFormularioSuppvDTO;
import bo.gob.bja.suppv.entitiesDtos.FormularioSuppvDTO;
import bo.gob.bja.suppv.entitiesDtos.GestionSuppvDTO;

public interface ISuppvDTOService {

	public List<GestionSuppvDTO> getAllGestionSuppv();
	
	public List<BeneficiarioSuppvDTO> getAllBeneficiarioSuppv(String gestion, String codigo, String busqueda, String verificado); 
	
	public List<FormularioSuppvDTO> getAllFormularioSuppv(String gestion, Long idMadre); 
	
	public List<DetalleFormularioSuppvDTO> getAllDetalleFormularioSuppv(String gestion, Long idMadre); 
	
    public void updateFormularioSUPPV(Long idformulario, String estado);
}
