package bo.gob.bja.pbja.services;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

import bo.gob.bja.pbja.entities.Persona;

public interface IPersonaService {

    public List<Persona> findAll();

    public Persona findById(Long id);

    public Persona save(Persona persona);

    public void delete(Long id);

    public List<Persona> findPersonaBusqueda(String nroDocumento, String complemento, Date fechaNacimiento);
}
