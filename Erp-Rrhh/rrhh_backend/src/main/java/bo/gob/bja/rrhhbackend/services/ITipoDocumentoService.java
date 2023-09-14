package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import bo.gob.bja.rrhhbackend.entities.TipoDocumento;

public interface ITipoDocumentoService {
    
    public List<TipoDocumento> findAll();

    public TipoDocumento findById(Long id);

    public TipoDocumento save(TipoDocumento tipoDocumento);

    public void delete(Long id);
    
    public List<TipoDocumento> findByEstadoRegistro(Boolean estado_registro);
}
