package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import bo.gob.bja.rrhhbackend.entities.Requisito;

public interface IRequisitoService {
    
    public List<Requisito> findAll();

    public Requisito findById(Long id);

    public Requisito save(Requisito requisito);

    public void delete(Long id);

    public List<Requisito> findByEstadoTrue();
}
