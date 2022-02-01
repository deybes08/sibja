package bo.gob.presidencia.appeo.implement;

import bo.gob.presidencia.appeo.dao.IEntidadDao;
import bo.gob.presidencia.appeo.entities.Entidad;
import bo.gob.presidencia.appeo.services.IEntidadService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EntidadServiceImpl implements IEntidadService{
    
    @Autowired
    private IEntidadDao entidadDao;

    @Override
    @Transactional(readOnly = true)
    public List<Entidad> findByAll() {
        return (List<Entidad>) entidadDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Entidad findById(Long id) {
        return entidadDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Entidad save(Entidad entidad) {
        return entidadDao.save(entidad);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Entidad> findByEstadoRegistro() {
        return entidadDao.findByEstadoRegistro(true);
    }
   
}
