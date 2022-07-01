package bo.gob.bja.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.ITipoDocumentoSegipDao;
import bo.gob.bja.rrhhbackend.entities.TipoDocumentoSegip;
import bo.gob.bja.rrhhbackend.services.ITipoDocumentoSegipService;

@Service
public class TipoDocumentoSegipImpl implements ITipoDocumentoSegipService {
    
    @Autowired
    private ITipoDocumentoSegipDao tipoDocumentoSegipDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<TipoDocumentoSegip> findAll(){
        return (List<TipoDocumentoSegip>) tipoDocumentoSegipDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public TipoDocumentoSegip findById(Long id) {
        return tipoDocumentoSegipDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public TipoDocumentoSegip save(TipoDocumentoSegip tipoDocumentoSegip) {
        return tipoDocumentoSegipDao.save(tipoDocumentoSegip);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        tipoDocumentoSegipDao.deleteById(id);
    }
}
