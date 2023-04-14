package bo.gob.bja.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.ITipoAdendaDao;
import bo.gob.bja.rrhhbackend.entities.TipoAdenda;
import bo.gob.bja.rrhhbackend.services.ITipoAdendaService;

@Service
public class TipoAdendaServiceImpl implements ITipoAdendaService{
 
    @Autowired
    private ITipoAdendaDao tipoAdendaDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<TipoAdenda> findAll(){
        return (List<TipoAdenda>) tipoAdendaDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public TipoAdenda findById(Long id) {
        return tipoAdendaDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public TipoAdenda save(TipoAdenda tipoAdenda) {
        return tipoAdendaDao.save(tipoAdenda);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        tipoAdendaDao.deleteById(id);
    }

    @Override
    public List<TipoAdenda> findByEstadoTrue() {
        return tipoAdendaDao.findByEstadoTrue();
    }
}
