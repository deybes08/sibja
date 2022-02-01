package bo.gob.presidencia.correspondencia.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.presidencia.correspondencia.entities.TipoDocumento;

public interface ITipoDocumentoService {
    
    public List<TipoDocumento> findAll();

    public TipoDocumento findById(Long id);

    public TipoDocumento save(TipoDocumento tipoDocumento);

    public void delete(Long id);

    public Page<TipoDocumento> buscarTipoDocumento(String tipo, Pageable pageable);
}
