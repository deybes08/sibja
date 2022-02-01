package bo.gob.presidencia.rrhhbackend.services;

import java.util.List;

import bo.gob.presidencia.rrhhbackend.entities.Institucion;

public interface IInstitucionService {
    
    public List<Institucion> findAll();

    public Institucion findById(Long id);

    public Institucion save(Institucion institucion);

    public void delete(Long id);
}
