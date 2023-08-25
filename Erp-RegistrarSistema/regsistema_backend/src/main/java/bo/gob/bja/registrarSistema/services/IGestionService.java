package bo.gob.bja.registrarSistema.services;

import java.util.List;

import bo.gob.bja.registrarSistema.entities.Gestion;

public interface IGestionService {
    
    public List<Gestion> findAll();

    public Gestion findById(Long id);

    public Gestion save(Gestion gestion);

    public void delete(Long id);

    public Gestion findByEstado();

    public List<Gestion> listGestionOrderByDesc();
}
