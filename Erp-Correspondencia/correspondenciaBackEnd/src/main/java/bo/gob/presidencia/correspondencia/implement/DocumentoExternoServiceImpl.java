package bo.gob.presidencia.correspondencia.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.correspondencia.dao.IDocumentoExternoDao;
import bo.gob.presidencia.correspondencia.entities.DocumentoExterno;
import bo.gob.presidencia.correspondencia.services.IDocumentoExternoService;

@Service
public class DocumentoExternoServiceImpl implements IDocumentoExternoService{
    
    @Autowired
    private IDocumentoExternoDao documentoExternoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<DocumentoExterno> findAll(){
        return (List<DocumentoExterno>) documentoExternoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public DocumentoExterno findById(Long id) {
        return documentoExternoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public DocumentoExterno save(DocumentoExterno documentoExterno) {
        return documentoExternoDao.save(documentoExterno);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        documentoExternoDao.deleteById(id);
    }
}
