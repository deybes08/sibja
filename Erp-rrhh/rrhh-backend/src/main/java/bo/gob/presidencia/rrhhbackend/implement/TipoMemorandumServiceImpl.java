package bo.gob.presidencia.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.rrhhbackend.dao.ITipoMemorandumDao;
import bo.gob.presidencia.rrhhbackend.entities.TipoMemorandum;
import bo.gob.presidencia.rrhhbackend.services.ITipoMemorandumService;

@Service
public class TipoMemorandumServiceImpl implements ITipoMemorandumService{
    
    @Autowired
    private ITipoMemorandumDao tipoMemorandumDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<TipoMemorandum> findAll(){
        return (List<TipoMemorandum>) tipoMemorandumDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public TipoMemorandum findById(Long id) {
        return tipoMemorandumDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public TipoMemorandum save(TipoMemorandum tipoMemorandum) {
        return tipoMemorandumDao.save(tipoMemorandum);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        tipoMemorandumDao.deleteById(id);
    }
}
