package bo.gob.presidencia.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.rrhhbackend.dao.ITipoInfraccionDao;
import bo.gob.presidencia.rrhhbackend.entities.TipoInfraccion;
import bo.gob.presidencia.rrhhbackend.services.ITipoInfraccionService;

@Service
public class TipoInfraccionServiceImpl implements ITipoInfraccionService{
    
    @Autowired
    private ITipoInfraccionDao tipoInfraccionDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<TipoInfraccion> findAll(){
        return (List<TipoInfraccion>) tipoInfraccionDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public TipoInfraccion findById(Long id) {
        return tipoInfraccionDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public TipoInfraccion save(TipoInfraccion tipoInfraccion) {
        return tipoInfraccionDao.save(tipoInfraccion);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        tipoInfraccionDao.deleteById(id);
    }
}
