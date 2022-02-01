package bo.gob.presidencia.appeo.implement;

import bo.gob.presidencia.appeo.dao.ICargosDao;
import bo.gob.presidencia.appeo.entities.Cargos;
import bo.gob.presidencia.appeo.services.ICargosService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CargosServiceImpl implements ICargosService{
    
    @Autowired
    private ICargosDao cargoDao;

    @Override
    @Transactional(readOnly = true)
    public List<Cargos> findByAll() {
        return (List<Cargos>) cargoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Cargos findById(Long id) {
        return cargoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Cargos save(Cargos cargos) {
        return cargoDao.save(cargos);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Cargos> findByEstadoRegistro() {
        return cargoDao.findByEstadoRegistro(true);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<Cargos> findCargos(String descripcion, Pageable pageable) {
        return cargoDao.findCargos(descripcion, pageable);
    }
       
}
