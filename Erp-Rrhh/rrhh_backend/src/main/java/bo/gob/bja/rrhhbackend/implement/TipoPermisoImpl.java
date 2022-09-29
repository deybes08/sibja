package bo.gob.bja.rrhhbackend.implement;

import bo.gob.bja.rrhhbackend.dao.ITipoPermisoDao;
import bo.gob.bja.rrhhbackend.entities.TipoPermiso;
import bo.gob.bja.rrhhbackend.services.ITipoPermisoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TipoPermisoImpl implements ITipoPermisoService {

    @Autowired
    private ITipoPermisoDao tipoPermisoDao;

    @Override
    @Transactional(readOnly = true)
    public List<TipoPermiso> findAll() {
        return (List<TipoPermiso>) tipoPermisoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public TipoPermiso findById(Long id) {
        return tipoPermisoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public TipoPermiso save(TipoPermiso tipoPermiso) {
        return tipoPermisoDao.save(tipoPermiso);
    }

    @Override
    public void delete(Long id) {
        tipoPermisoDao.deleteById(id);
    }

    @Override
    public Page<TipoPermiso> findByTipoPermisoAndDescripcion(String valor, Pageable pageable) {
        return tipoPermisoDao.findByTipoPermisoAndDescripcion(valor, pageable);
    }


}
