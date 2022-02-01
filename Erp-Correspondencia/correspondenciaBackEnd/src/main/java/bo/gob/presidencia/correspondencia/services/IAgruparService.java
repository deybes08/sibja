package bo.gob.presidencia.correspondencia.services;

import java.util.List;

import bo.gob.presidencia.correspondencia.entities.Agrupar;

public interface IAgruparService {
    
    public List<Agrupar> findAll();

    public Agrupar findById(Long id);

    public Agrupar save(Agrupar agrupar);

    public void delete(Long id);
}
