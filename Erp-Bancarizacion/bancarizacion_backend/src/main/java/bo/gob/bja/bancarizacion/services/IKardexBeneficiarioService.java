package bo.gob.bja.bancarizacion.services;

import java.util.List;

import bo.gob.bja.bancarizacion.entitiesDtos.CorresponsabilidadesBeneficiarioDTO;

public interface IKardexBeneficiarioService {
    
	public List<CorresponsabilidadesBeneficiarioDTO> findAllKardexBeneficiario(Long idbeneficiario);
}
