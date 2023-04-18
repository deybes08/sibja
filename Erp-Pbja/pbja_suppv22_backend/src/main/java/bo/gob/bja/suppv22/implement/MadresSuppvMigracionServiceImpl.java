package bo.gob.bja.suppv22.implement;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv22.daoSecondary.IMadresSuppvMigracionDao;
import bo.gob.bja.suppv22.entitiesSecondary.MadresSuppvMigracion;
import bo.gob.bja.suppv22.services.IMadresSuppvMigracionService;

@Service
public class MadresSuppvMigracionServiceImpl implements IMadresSuppvMigracionService {
    
    @Autowired
	private IMadresSuppvMigracionDao madresSuppvMigracionDao;

    @Override
    @Transactional(readOnly = true)
	public List<MadresSuppvMigracion> buscaGestanteSuppvMigrado(Long id) {
    	return madresSuppvMigracionDao.buscaGestanteSuppvMigrado(id);
	}

	@Override
    @Transactional
    public int actualizaGestanteSuppvMigrado(String fum, Long idMadre) {
        return madresSuppvMigracionDao.actualizaGestanteSuppvMigrado(fum, idMadre);
    }
}
