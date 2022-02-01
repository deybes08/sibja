package bo.gob.presidencia.correspondencia.services;

import java.util.List;

import bo.gob.presidencia.correspondencia.entities.DocumentoInterno;

public interface IDocumentoInernoService {
    
    public List<DocumentoInterno> findAll();

    public DocumentoInterno findById(Long id);

    public DocumentoInterno save(DocumentoInterno DocumentoInterno);

    public void delete(Long id);
}
