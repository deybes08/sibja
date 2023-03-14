package bo.gob.bja.suppv.implement;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv.daoSecondary.IMadresSuppvMigracionDao;
import bo.gob.bja.suppv.entitiesSecondary.MadresSuppvMigracion;
import bo.gob.bja.suppv.services.IMadresSuppvMigracionService;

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
