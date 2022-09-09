package bo.gob.bja.bancarizacion.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.bancarizacion.daoSecondary.IControlesBeneficiarioDTODao;
import bo.gob.bja.bancarizacion.daoSecondary.IControlesObservadosDTODao;
import bo.gob.bja.bancarizacion.daoSecondary.ICorresponsabilidadesBeneficiarioDTODao;
import bo.gob.bja.bancarizacion.entitiesSecondary.ControlesBeneficiarioDTO;
import bo.gob.bja.bancarizacion.entitiesSecondary.ControlesObservadosDTO;
import bo.gob.bja.bancarizacion.entitiesSecondary.CorresponsabilidadesBeneficiarioDTO;
import bo.gob.bja.bancarizacion.services.ISeguimientoBeneficiarioService;

@Service
public class SeguimientoBeneficiarioServiceImpl implements ISeguimientoBeneficiarioService{
	
	@Autowired
	private ICorresponsabilidadesBeneficiarioDTODao corresponsabilidadesBeneficiarioDTODao;
	
	@Autowired
	private IControlesBeneficiarioDTODao controlesBeneficiarioDTODao;
	
	@Autowired
	private IControlesObservadosDTODao controlesObservadosDTODao;

	@Override
    @Transactional(readOnly = true)
	public List<CorresponsabilidadesBeneficiarioDTO> findAllCorresponsabilidadBeneficiario(Long idbeneficiario) {
    	return corresponsabilidadesBeneficiarioDTODao.findAllCorresponsabilidadBeneficiario(idbeneficiario);
	}
	
	@Override
    @Transactional(readOnly = true)
	public List<ControlesBeneficiarioDTO> findAllControlesActivadosAbono(Long idcorresponsabilidad) {
    	return controlesBeneficiarioDTODao.findAllControlesActivadosAbono(idcorresponsabilidad);
	}

	@Override
    @Transactional(readOnly = true)
	public List<ControlesBeneficiarioDTO> findAllControlesPagadosAbono(Long idcorresponsabilidad) {
    	return controlesBeneficiarioDTODao.findAllControlesPagadosAbono(idcorresponsabilidad);
	}

	@Override
    @Transactional(readOnly = true)
	public List<ControlesObservadosDTO> findAllControlesObservadosAbono(Long idcorresponsabilidad) {
    	return controlesObservadosDTODao.findAllControlesObservadosAbono(idcorresponsabilidad);
	}

}
