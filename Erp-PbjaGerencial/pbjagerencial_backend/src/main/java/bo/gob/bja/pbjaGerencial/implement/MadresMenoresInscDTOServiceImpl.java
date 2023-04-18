package bo.gob.bja.pbjaGerencial.implement;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbjaGerencial.daoSecondary.IMadresMenoresInscDTODao;
import bo.gob.bja.pbjaGerencial.entitiesSecondary.MadresMenoresInscDTO;
import bo.gob.bja.pbjaGerencial.services.IMadresMenoresInscDTOService;

@Service
public class MadresMenoresInscDTOServiceImpl implements IMadresMenoresInscDTOService{

	@Autowired
    private IMadresMenoresInscDTODao madresMenoresInscDTODao;

    @Override
    @Transactional(readOnly = true)
	public List<MadresMenoresInscDTO> listMadresMenoresInscritos(Date fechaInicio, Date fechaFin, String depto) {
		return (List<MadresMenoresInscDTO>)  madresMenoresInscDTODao.listMadresMenoresInscritos(fechaInicio, fechaFin, depto);
	}
}
