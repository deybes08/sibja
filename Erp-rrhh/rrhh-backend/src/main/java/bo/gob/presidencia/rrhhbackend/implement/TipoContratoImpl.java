package bo.gob.presidencia.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.rrhhbackend.dao.ITipoContratoDao;
import bo.gob.presidencia.rrhhbackend.entities.TipoContrato;
import bo.gob.presidencia.rrhhbackend.services.ITipoContratoService;

@Service
public class TipoContratoImpl implements ITipoContratoService {
    
    @Autowired
    private ITipoContratoDao tipoContratoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<TipoContrato> findAll(){
        return (List<TipoContrato>) tipoContratoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public TipoContrato findById(Long id) {
        return tipoContratoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public TipoContrato save(TipoContrato tipoContrato) {
        return tipoContratoDao.save(tipoContrato);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        tipoContratoDao.deleteById(id);
    }
}
