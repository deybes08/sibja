package bo.gob.bja.rrhhbackend.implement;

import bo.gob.bja.rrhhbackend.dao.IPermisoEspecialDao;
import bo.gob.bja.rrhhbackend.entities.PermisoEspecial;
import bo.gob.bja.rrhhbackend.services.IPermisoEspecialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PermisoEspecialServiceImpl implements IPermisoEspecialService {

    @Autowired
    private IPermisoEspecialDao permisoEspecialDao;

    @Override
    @Transactional(readOnly = true)
    public Page<PermisoEspecial> findAll(Pageable page) {
        return (Page<PermisoEspecial>) permisoEspecialDao.findAll(page);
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
