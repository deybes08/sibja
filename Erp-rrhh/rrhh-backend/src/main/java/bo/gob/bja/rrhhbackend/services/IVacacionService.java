package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import bo.gob.bja.rrhhbackend.entities.Vacacion;

public interface IVacacionService {
    
    public List<Vacacion> findAll();

    public Vacacion findById(Long id);

    public Vacacion save(Vacacion vacacion);

    public void delete(Long id);
}
