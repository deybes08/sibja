package bo.gob.bja.pbja.services;
import java.util.List;

import bo.gob.bja.pbja.entities.Gestante;

public interface IGestanteService {
    
    public List<Gestante> findAll();

    public Gestante findById(Long id);

    public Gestante save(Gestante gestante);

    public void delete(Long id);
}
