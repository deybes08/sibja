package bo.gob.presidencia.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.rrhhbackend.dao.ITipoSancionDao;
import bo.gob.presidencia.rrhhbackend.entities.TipoSancion;
import bo.gob.presidencia.rrhhbackend.services.ITipoSancionService;

@Service
public class TipoSancionServiceImpl implements ITipoSancionService{
    
    @Autowired
    private ITipoSancionDao tipoSancionDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<TipoSancion> findAll(){
        return (List<TipoSancion>) tipoSancionDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public TipoSancion findById(Long id) {
        return tipoSancionDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public TipoSancion save(TipoSancion tipoSancion) {
        return tipoSancionDao.save(tipoSancion);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        tipoSancionDao.deleteById(id);
    }
}
