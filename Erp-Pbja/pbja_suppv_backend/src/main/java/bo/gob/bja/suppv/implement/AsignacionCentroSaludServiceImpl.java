package bo.gob.bja.suppv.implement;

import bo.gob.bja.suppv.dao.IAsignacionCentroSaludDao;
import bo.gob.bja.suppv.entities.AsignacionCentroSalud;
import bo.gob.bja.suppv.services.IAsignacionCentroSaludService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AsignacionCentroSaludServiceImpl implements IAsignacionCentroSaludService {

    @Autowired
    private IAsignacionCentroSaludDao asignacionCentroSaludSaludDao;

    @Override
    public AsignacionCentroSalud findAsignacionCentroSalud(Long idPersona, Long idCentroSalud) {
        return asignacionCentroSaludSaludDao.findAsignacionCentroSalud(idPersona, idCentroSalud);
    }

    @Override
    public AsignacionCentroSalud findById(Long id) {
        return asignacionCentroSaludSaludDao.findById(id).orElse(null);
    }

	@Override
	public AsignacionCentroSalud findAsignacionIdCentroSalud(Long idCentroSalud) {
		return asignacionCentroSaludSaludDao.findAsignacionIdCentroSalud(idCentroSalud);
	}

	@Override
	public AsignacionCentroSalud findAsignacionIdCentroSaludValidacion(Long idCentroSalud) {
		return asignacionCentroSaludSaludDao.findAsignacionIdCentroSaludValidacion(idCentroSalud);
	}
}
