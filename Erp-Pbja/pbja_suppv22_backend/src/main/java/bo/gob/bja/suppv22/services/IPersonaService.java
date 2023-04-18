package bo.gob.bja.suppv22.services;

import java.util.Date;
import java.util.List;

import bo.gob.bja.suppv22.entities.Persona;

public interface IPersonaService {

    public List<Persona> findAll();

    public Persona findById(Long id);

    public Persona save(Persona persona);

    public void delete(Long id);

    public List<Persona> findPersonaBusqueda(String nroDocumento, String complemento, Date fechaNacimiento);
}
