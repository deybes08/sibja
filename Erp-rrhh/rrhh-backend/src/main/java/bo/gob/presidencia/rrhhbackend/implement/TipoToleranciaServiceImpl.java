package bo.gob.presidencia.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.rrhhbackend.dao.ITipoToleranciaDao;
import bo.gob.presidencia.rrhhbackend.entities.TipoTolerancia;
import bo.gob.presidencia.rrhhbackend.services.ITipoToleranciaService;

@Service
public class TipoToleranciaServiceImpl implements ITipoToleranciaService{
    
    @Autowired
    private ITipoToleranciaDao tipoToleranciaDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<TipoTolerancia> findAll(){
        return (List<TipoTolerancia>) tipoToleranciaDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public TipoTolerancia findById(Long id) {
        return tipoToleranciaDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public TipoTolerancia save(TipoTolerancia tipoTolerancia) {
        return tipoToleranciaDao.save(tipoTolerancia);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        tipoToleranciaDao.deleteById(id);
    }
}
