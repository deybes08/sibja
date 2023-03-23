package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import bo.gob.bja.rrhhbackend.entities.TipoInfraccion;

public interface ITipoInfraccionService {
    
    public List<TipoInfraccion> findAll();

    public TipoInfraccion findById(Long id);

    public TipoInfraccion save(TipoInfraccion tipoInfraccion);

    public void delete(Long id);
}
