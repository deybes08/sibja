package bo.gob.bja.pbjaGerencial.services;

import java.time.LocalDate;
import java.util.List;

import bo.gob.bja.pbjaGerencial.entitiesDtos.CorresponsabilidadesBeneficiarioExtDTO;
import bo.gob.bja.pbjaGerencial.entitiesDtos.BeneficiarioExtDTO;

public interface IBeneficiarioExtDTOService {

	public List<BeneficiarioExtDTO> findBeneficiarioExtDTO(String carnet,LocalDate fechaNacimiento);

	public List<BeneficiarioExtDTO> findBeneficiarioExtCiDTO(String carnet);

	public List<CorresponsabilidadesBeneficiarioExtDTO> findAllKardexBeneficiarioExtDTO(Long idbeneficiario);
}
