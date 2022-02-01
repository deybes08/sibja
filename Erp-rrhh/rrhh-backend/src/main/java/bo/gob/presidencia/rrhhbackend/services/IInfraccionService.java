package bo.gob.presidencia.rrhhbackend.services;

import java.util.List;

import bo.gob.presidencia.rrhhbackend.entities.Infraccion;

public interface IInfraccionService {
    
    public List<Infraccion> findAll();

    public Infraccion findById(Long id);

    public Infraccion save(Infraccion infraccion);

    public void delete(Long id);
}
