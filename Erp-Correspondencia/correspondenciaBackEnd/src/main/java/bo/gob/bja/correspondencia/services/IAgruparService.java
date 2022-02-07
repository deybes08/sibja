package bo.gob.bja.correspondencia.services;

import java.util.List;

import bo.gob.bja.correspondencia.entities.Agrupar;

public interface IAgruparService {
    
    public List<Agrupar> findAll();

    public Agrupar findById(Long id);

    public Agrupar save(Agrupar agrupar);

    public void delete(Long id);
}
