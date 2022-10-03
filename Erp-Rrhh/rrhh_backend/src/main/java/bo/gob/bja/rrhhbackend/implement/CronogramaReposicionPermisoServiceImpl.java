package bo.gob.bja.rrhhbackend.implement;

import bo.gob.bja.rrhhbackend.dao.ICronogramaReposicionPermisoDao;
import bo.gob.bja.rrhhbackend.entities.CronogramaReposicionPermiso;
import bo.gob.bja.rrhhbackend.services.ICronogramaReposicionPermisoService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CronogramaReposicionPermisoServiceImpl implements ICronogramaReposicionPermisoService {

    @Autowired
    private ICronogramaReposicionPermisoDao cronogramaReposicionPermisoDao;

    @Override
    @Transactional(readOnly = true)
    public List<CronogramaReposicionPermiso> findByIdJustificacion(Long id) {
        return cronogramaReposicionPermisoDao.findByIdJustificacion(id);
    }

    @Override
    @Transactional
    public CronogramaReposicionPermiso save(CronogramaReposicionPermiso cronogramaReposicionPermiso) {
        return cronogramaReposicionPermisoDao.save(cronogramaReposicionPermiso);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        cronogramaReposicionPermisoDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public CronogramaReposicionPermiso findById(Long id) {
        return cronogramaReposicionPermisoDao.findById(id).orElse(null);
    }
}
