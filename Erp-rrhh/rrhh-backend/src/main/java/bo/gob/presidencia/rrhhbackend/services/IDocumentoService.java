package bo.gob.presidencia.rrhhbackend.services;

import java.util.List;

import bo.gob.presidencia.rrhhbackend.entities.Documento;
import bo.gob.presidencia.rrhhbackend.entities.Requisito;

public interface IDocumentoService {
    
    public List<Documento> findAll();

    public Documento findById(Long id);

    public Documento save(Documento documento);

    public void delete(Long id);

    public List<Documento> findByRequisito(Requisito requisito);
}
