package bo.gob.bja.pbjaGerencial.services;

import java.util.List;

import bo.gob.bja.pbjaGerencial.entities.GestionSuppvDTO;

public interface ISuppvDTOService {
	
    public List<GestionSuppvDTO> findAllYearsSuppv(); 
}
