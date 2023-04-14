package bo.gob.bja.rrhhbackend.implement;

import bo.gob.bja.rrhhbackend.entities.RevisionPermiso;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import bo.gob.bja.rrhhbackend.services.IRevisionPermisoService;
import bo.gob.bja.rrhhbackend.dao.IRevisionPermisoDao;

@Service
public class RevisionPermisoServiceImpl implements IRevisionPermisoService {

    @Autowired
    private IRevisionPermisoDao permisoEspecialSuperiorDao;

    @Override
    @Transactional(readOnly = true)
    public Page<RevisionPermiso> findAll(Pageable page) {
        return (Page<RevisionPermiso>) permisoEspecialSuperiorDao.findAll(page);
    }

    @Override
    @Transactional(readOnly = true)
    public RevisionPermiso findById(Long id) {
        return permisoEspecialSuperiorDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public RevisionPermiso save(RevisionPermiso permisoEspecialSuperior) {
        return permisoEspecialSuperiorDao.save(permisoEspecialSuperior);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        permisoEspecialSuperiorDao.deleteById(id);
    }

    @Override
    @Transactional
    public RevisionPermiso findByIdJustificacion(Long id) {
        return permisoEspecialSuperiorDao.findByJustificacion_IdJustificacion(id);
    }
}
