package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import bo.gob.bja.rrhhbackend.entities.TipoDocumentoSegip;

public interface ITipoDocumentoSegipService {
    
    public List<TipoDocumentoSegip> findAll();

    public TipoDocumentoSegip findById(Long id);

    public TipoDocumentoSegip save(TipoDocumentoSegip genero);

    public void delete(Long id);
}
