package bo.gob.presidencia.correspondencia.services;

import java.util.List;

import bo.gob.presidencia.correspondencia.entities.DocumentoExterno;

public interface IDocumentoExternoService {
    
    public List<DocumentoExterno> findAll();

    public DocumentoExterno findById(Long id);

    public DocumentoExterno save(DocumentoExterno DocumentoExterno);

    public void delete(Long id);
}
