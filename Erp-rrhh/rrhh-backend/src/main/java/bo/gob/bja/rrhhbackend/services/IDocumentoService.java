package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import bo.gob.bja.rrhhbackend.entities.Documento;
import bo.gob.bja.rrhhbackend.entities.Requisito;

public interface IDocumentoService {
    
    public List<Documento> findAll();

    public Documento findById(Long id);

    public Documento save(Documento documento);

    public void delete(Long id);

    public List<Documento> findByRequisito(Requisito requisito);
}
