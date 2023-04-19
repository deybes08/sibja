package bo.gob.bja.suppv.services;

import java.util.List;

import org.springframework.data.domain.Pageable;

import bo.gob.bja.suppv.entitiesDtos.BeneficiarioSuppvDTO;
import bo.gob.bja.suppv.entitiesDtos.GestionSuppvDTO;

public interface ISuppvDTOService {

	public List<GestionSuppvDTO> getAllGestionSuppv();
	
	public List<BeneficiarioSuppvDTO> getAllBeneficiarioSuppv(Pageable page, String gestion, Long idestablecimiento); 
}
