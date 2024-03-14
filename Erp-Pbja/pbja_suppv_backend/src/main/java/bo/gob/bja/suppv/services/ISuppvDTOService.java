package bo.gob.bja.suppv.services;

import java.time.LocalDate;
import java.util.List;

import bo.gob.bja.suppv.entitiesDtos.BeneficiarioSuppvDTO;
import bo.gob.bja.suppv.entitiesDtos.DetalleFormularioSuppvDTO;
import bo.gob.bja.suppv.entitiesDtos.FormularioSuppvDTO;
import bo.gob.bja.suppv.entitiesDtos.GestionSuppvDTO;

public interface ISuppvDTOService {

	public List<GestionSuppvDTO> getAllGestionSuppv();
	
	public List<BeneficiarioSuppvDTO> getAllBeneficiarioSuppv(String gestion, String codigo, String busqueda, String verificado); 
	
	public List<BeneficiarioSuppvDTO> getAllBeneficiarioSuppvGlobal(String gestion, String busqueda, String verificado); 
	
	public List<FormularioSuppvDTO> getAllFormularioSuppv(String gestion, Long idMadre); 
	
	public List<DetalleFormularioSuppvDTO> getAllDetalleFormularioSuppv(String gestion, Long idMadre); 
	
    public void updateFormularioSUPPV(Long idformulario, String estado);
    
    public List<BeneficiarioSuppvDTO> getAllBeneficiarySuppvActivation(LocalDate starDate, LocalDate endDate, String code, String search, String verified); 

    public List<FormularioSuppvDTO> getAllFormSuppvActivation(LocalDate starDate, LocalDate endDate, Long idMother); 
	
    public List<DetalleFormularioSuppvDTO> getAllDetailFormSuppvActivation(LocalDate starDate, LocalDate endDate, Long idMother); 
	
  
}
