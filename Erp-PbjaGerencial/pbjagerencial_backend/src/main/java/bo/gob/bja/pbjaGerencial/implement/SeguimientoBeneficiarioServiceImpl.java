package bo.gob.bja.pbjaGerencial.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbjaGerencial.daoSecondary.IControlesBeneficiarioDTODao;
import bo.gob.bja.pbjaGerencial.daoSecondary.IControlesObservadosDTODao;
import bo.gob.bja.pbjaGerencial.daoSecondary.ICorresponsabilidadesBeneficiarioDTODao;
import bo.gob.bja.pbjaGerencial.entitiesSecondary.ControlesBeneficiarioDTO;
import bo.gob.bja.pbjaGerencial.entitiesSecondary.ControlesObservadosDTO;
import bo.gob.bja.pbjaGerencial.entitiesSecondary.CorresponsabilidadesBeneficiarioDTO;
import bo.gob.bja.pbjaGerencial.services.ISeguimientoBeneficiarioService;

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
	public List<ControlesBeneficiarioDTO> findAllControlesActivadosPagadosAbono(Long idcorresponsabilidad) {
    	return controlesBeneficiarioDTODao.findAllControlesActivadosPagadosAbono(idcorresponsabilidad);
	}
	
	@Override
    @Transactional(readOnly = true)
	public List<ControlesObservadosDTO> findAllControlesObservadosAbono(Long idcorresponsabilidad) {
    	return controlesObservadosDTODao.findAllControlesObservadosAbono(idcorresponsabilidad);
	}

}
