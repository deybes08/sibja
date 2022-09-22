package bo.gob.bja.rrhhbackend.implement;

import bo.gob.bja.rrhhbackend.dao.IPermisoEspecialDao;
import bo.gob.bja.rrhhbackend.entities.PermisoEspecial;
import bo.gob.bja.rrhhbackend.services.IPermisoEspecialService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PermisoEspecialServiceImpl implements IPermisoEspecialService {

    @Autowired
    private IPermisoEspecialDao permisoEspecialDao;

    @Override
    @Transactional(readOnly = true)
    public List<PermisoEspecial> findAll(Integer mes, Long id) {
        return (List<PermisoEspecial>) permisoEspecialDao.findAll(mes, id);
    }

    @Override
    @Transactional(readOnly = true)
    public PermisoEspecial findById(Long id) {
        return permisoEspecialDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public PermisoEspecial save(PermisoEspecial permisoEspecial) {
        return permisoEspecialDao.save(permisoEspecial);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        permisoEspecialDao.deleteById(id);
    }

}
