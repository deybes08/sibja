package bo.gob.presidencia.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.rrhhbackend.dao.IPisoDao;
import bo.gob.presidencia.rrhhbackend.entities.Infraestructura;
import bo.gob.presidencia.rrhhbackend.entities.Piso;
import bo.gob.presidencia.rrhhbackend.services.IPisoService;

@Service
public class PisoServiceImpl implements IPisoService{
    
    @Autowired
    private IPisoDao pisoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Piso> findAll(){
        return (List<Piso>) pisoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Piso findById(Long id) {
        return pisoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Piso save(Piso piso) {
        return pisoDao.save(piso);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        pisoDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Piso> findByInfraestructura(Infraestructura infraestructura) {
        return pisoDao.findByInfraestructura(infraestructura);
    }
}
