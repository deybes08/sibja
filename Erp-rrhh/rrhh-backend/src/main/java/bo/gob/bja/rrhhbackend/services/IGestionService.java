package bo.gob.presidencia.rrhhbackend.services;

import java.util.List;

import bo.gob.presidencia.rrhhbackend.entities.Gestion;

public interface IGestionService {
    
    public List<Gestion> findAll();

    public Gestion findById(Long id);

    public Gestion save(Gestion gestion);

    public void delete(Long id);
}
