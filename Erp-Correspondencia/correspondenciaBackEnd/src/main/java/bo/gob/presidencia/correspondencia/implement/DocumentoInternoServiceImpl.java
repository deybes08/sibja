package bo.gob.presidencia.correspondencia.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.correspondencia.dao.IDocumentoInternoDao;
import bo.gob.presidencia.correspondencia.entities.DocumentoInterno;
import bo.gob.presidencia.correspondencia.services.IDocumentoInernoService;

@Service
public class DocumentoInternoServiceImpl implements IDocumentoInernoService{
    
    @Autowired
    private IDocumentoInternoDao documentoInternoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<DocumentoInterno> findAll(){
        return (List<DocumentoInterno>) documentoInternoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public DocumentoInterno findById(Long id) {
        return documentoInternoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public DocumentoInterno save(DocumentoInterno documentoInterno) {
        return documentoInternoDao.save(documentoInterno);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        documentoInternoDao.deleteById(id);
    }
}
