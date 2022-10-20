package bo.gob.bja.pbjaGerencial.services;

import java.util.List;

import bo.gob.bja.pbjaGerencial.entitiesDtos.CorresponsabilidadesBeneficiarioDTO;

public interface IKardexBeneficiarioService {
    
	public List<CorresponsabilidadesBeneficiarioDTO> findAllKardexBeneficiario(Long idbeneficiario);
}
