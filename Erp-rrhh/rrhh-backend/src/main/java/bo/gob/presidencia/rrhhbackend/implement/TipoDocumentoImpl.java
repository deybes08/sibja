package bo.gob.presidencia.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.rrhhbackend.dao.ITipoDocumentoDao;
import bo.gob.presidencia.rrhhbackend.entities.TipoDocumento;
import bo.gob.presidencia.rrhhbackend.services.ITipoDocumentoService;

@Service
public class TipoDocumentoImpl implements ITipoDocumentoService{

    @Autowired
    private ITipoDocumentoDao tipoDocumentoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<TipoDocumento> findAll(){
        return (List<TipoDocumento>) tipoDocumentoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public TipoDocumento findById(Long id) {
        return tipoDocumentoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public TipoDocumento save(TipoDocumento tipoDocumento) {
        return tipoDocumentoDao.save(tipoDocumento);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        tipoDocumentoDao.deleteById(id);
    }
}
