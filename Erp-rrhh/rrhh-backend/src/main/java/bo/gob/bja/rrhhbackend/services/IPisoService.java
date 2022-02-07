package bo.gob.presidencia.rrhhbackend.services;

import java.util.List;

import bo.gob.presidencia.rrhhbackend.entities.Infraestructura;
import bo.gob.presidencia.rrhhbackend.entities.Piso;

public interface IPisoService {
    
    public List<Piso> findAll();

    public Piso findById(Long id);

    public Piso save(Piso piso);

    public void delete(Long id);

    public List<Piso> findByInfraestructura(Infraestructura infraestructura);
}
