package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entities.Persona;

public interface IPersonaService {

    public List<Persona> findAll();

    public Persona findById(Long id);

    public Persona save(Persona persona);

    public void delete(Long id);
}
