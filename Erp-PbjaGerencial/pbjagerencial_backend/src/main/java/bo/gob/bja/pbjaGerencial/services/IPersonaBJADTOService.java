package bo.gob.bja.pbjaGerencial.services;

import java.time.LocalDate;
import java.util.List;

import bo.gob.bja.pbjaGerencial.entitiesDtos.CorresponsabilidadesBJADTO;
import bo.gob.bja.pbjaGerencial.entitiesDtos.PersonaBJADTO;

public interface IPersonaBJADTOService {

	public List<PersonaBJADTO> findAllPersonasBjaDTO(String carnet,LocalDate fechaNacimiento);
	
	public List<CorresponsabilidadesBJADTO> findAllKardexBeneficiarioDTO(Long idbeneficiario);
}
