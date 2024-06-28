package bo.gob.bja.suppv.implement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv.dao.ITipoDocumentoDao;
import bo.gob.bja.suppv.entities.TipoDocumento;
import bo.gob.bja.suppv.services.ITipoDocumentoService;

@Service
public class TipoDocumentoServiceImpl implements ITipoDocumentoService{

    @Autowired
    private ITipoDocumentoDao tipoDocumentoDao;

    @Override
    @Transactional(readOnly = true)
    public TipoDocumento findById(Long id) {
        return tipoDocumentoDao.findById(id).orElse(null);
    }
}
