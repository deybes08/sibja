package bo.gob.presidencia.rrhhbackend.services;

import java.util.List;

import bo.gob.presidencia.rrhhbackend.entities.TipoSancion;

public interface ITipoSancionService {
    
    public List<TipoSancion> findAll();

    public TipoSancion findById(Long id);

    public TipoSancion save(TipoSancion tipoSancion);

    public void delete(Long id);
}
