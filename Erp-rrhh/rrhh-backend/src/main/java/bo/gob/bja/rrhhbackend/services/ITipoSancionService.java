package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import bo.gob.bja.rrhhbackend.entities.TipoSancion;

public interface ITipoSancionService {
    
    public List<TipoSancion> findAll();

    public TipoSancion findById(Long id);

    public TipoSancion save(TipoSancion tipoSancion);

    public void delete(Long id);
}
