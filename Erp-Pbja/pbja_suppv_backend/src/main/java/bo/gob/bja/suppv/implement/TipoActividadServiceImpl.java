package bo.gob.bja.suppv.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv.dao.ITipoActividadDao;
import bo.gob.bja.suppv.entities.TipoActividad;
import bo.gob.bja.suppv.services.ITipoActividadService;

@Service
public class TipoActividadServiceImpl implements ITipoActividadService{
    
    @Autowired
    private ITipoActividadDao tipoActividadDao;

    @Override
    @Transactional(readOnly = true)
    public List<TipoActividad> findAll() {
        return (List<TipoActividad>) tipoActividadDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public TipoActividad findById(Long id) {
        return tipoActividadDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public TipoActividad save(TipoActividad tipoActividad) {
        return tipoActividadDao.save(tipoActividad);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        tipoActividadDao.deleteById(id);
    }

    @Override
    public List<TipoActividad> findByEstadoTrueAndEstadoRegistroTrue() {
        return tipoActividadDao.findByEstadoTrueAndEstadoRegistroTrue();
    }
}
