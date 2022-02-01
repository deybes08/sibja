package bo.gob.presidencia.rrhhbackend.services;

import java.util.List;

import bo.gob.presidencia.rrhhbackend.entities.Infraestructura;

public interface IInfraestructuraService {
    
    public List<Infraestructura> findAll();

    public Infraestructura findById(Long id);

    public Infraestructura save(Infraestructura infraestructura);

    public void delete(Long id);
}
