package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import bo.gob.bja.rrhhbackend.entities.Dependiente;

public interface IDependienteService {
    
    public List<Dependiente> findAll();

    public Dependiente findById(Long id);

    public Dependiente save(Dependiente dependiente);

    public void delete(Long id);
}
