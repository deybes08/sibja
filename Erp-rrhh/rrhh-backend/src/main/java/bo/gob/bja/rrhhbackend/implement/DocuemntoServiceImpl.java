package bo.gob.presidencia.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.rrhhbackend.dao.IDocumentoDao;
import bo.gob.presidencia.rrhhbackend.entities.Documento;
import bo.gob.presidencia.rrhhbackend.entities.Requisito;
import bo.gob.presidencia.rrhhbackend.services.IDocumentoService;

@Service
public class DocuemntoServiceImpl implements IDocumentoService {
    
    @Autowired
    private IDocumentoDao documentoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Documento> findAll(){
        return (List<Documento>) documentoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Documento findById(Long id) {
        return documentoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Documento save(Documento documento) {
        return documentoDao.save(documento);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        documentoDao.deleteById(id);
    }


    @Override
    @Transactional(readOnly = true)
    public List<Documento> findByRequisito(Requisito requisito){
        return (List<Documento>) documentoDao.findByRequisito(requisito);
    }
}
