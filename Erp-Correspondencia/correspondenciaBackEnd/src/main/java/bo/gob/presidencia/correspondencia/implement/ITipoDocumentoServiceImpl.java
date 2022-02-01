package bo.gob.presidencia.correspondencia.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.correspondencia.dao.ITipoDocumentoDao;
import bo.gob.presidencia.correspondencia.entities.TipoDocumento;
import bo.gob.presidencia.correspondencia.services.ITipoDocumentoService;

@Service
public class ITipoDocumentoServiceImpl implements ITipoDocumentoService{
    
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

    @Override
    public Page<TipoDocumento> buscarTipoDocumento(String tipo, Pageable pageable) {
        return tipoDocumentoDao.buscarTipoDocumento(tipo, pageable);
    }
}
