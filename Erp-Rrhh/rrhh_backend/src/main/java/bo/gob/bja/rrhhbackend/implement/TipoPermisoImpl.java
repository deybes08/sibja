package bo.gob.bja.rrhhbackend.implement;

import bo.gob.bja.rrhhbackend.dao.ITipoPermisoDao;
import bo.gob.bja.rrhhbackend.entities.TipoPermiso;
import bo.gob.bja.rrhhbackend.services.ITipoPermisoService;
import org.springframework.beans.factory.annotation.Autowired;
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

}
