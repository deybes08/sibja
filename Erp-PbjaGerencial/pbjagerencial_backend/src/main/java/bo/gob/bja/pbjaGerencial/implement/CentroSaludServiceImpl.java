package bo.gob.bja.pbjaGerencial.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbjaGerencial.daoSecondary.ICentroSaludDao;
import bo.gob.bja.pbjaGerencial.entitiesSecondary.CentroSalud;
import bo.gob.bja.pbjaGerencial.services.ICentroSaludService;

@Service
public class CentroSaludServiceImpl implements ICentroSaludService{

    @Autowired
    private ICentroSaludDao centroSaludDao;
    
    @Override
    @Transactional(readOnly = true)
	public List<CentroSalud> listCentroSaludByIdMunicipioAndIdRedSalud(Long IdMunicipio, Long IdRedSalud) {
		return (List<CentroSalud>) centroSaludDao.listCentroSaludByIdMunicipioAndIdRedSalud(IdMunicipio, IdRedSalud);
	}

    @Override
    @Transactional(readOnly = true)
	public List<CentroSalud> listCentroSaludByIdRedSalud(Long IdRedSalud) {
    	return (List<CentroSalud>) centroSaludDao.listCentroSaludByIdRedSalud(IdRedSalud);
	}

}
