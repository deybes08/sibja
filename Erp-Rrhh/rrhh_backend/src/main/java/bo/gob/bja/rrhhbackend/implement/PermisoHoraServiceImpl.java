package bo.gob.bja.rrhhbackend.implement;

import bo.gob.bja.rrhhbackend.dao.IPermisoHoraDao;
import bo.gob.bja.rrhhbackend.entities.PermisoHora;
import bo.gob.bja.rrhhbackend.services.IPermisoHoraService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PermisoHoraServiceImpl implements IPermisoHoraService {

    @Autowired
    private IPermisoHoraDao permisoHoraDao;

    @Override
    @Transactional(readOnly = true)
    public List<PermisoHora> findByIdJustificacion(Long id) {
        return permisoHoraDao.findByIdJustificacion(id);
    }

    @Override
    @Transactional
    public PermisoHora save(PermisoHora permisoHora) {
        return permisoHoraDao.save(permisoHora);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        permisoHoraDao.deleteById(id);
    }
}
