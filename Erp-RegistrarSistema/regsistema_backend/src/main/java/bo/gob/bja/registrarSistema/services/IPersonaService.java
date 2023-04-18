package bo.gob.bja.registrarSistema.services;

import java.util.List;

import bo.gob.bja.registrarSistema.entities.Persona;
import java.util.Date;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * IPersonaService
 */
public interface IPersonaService {

    public List<Persona> findAll();

    public Persona findById(Long id);

    public Persona save(Persona persona);

    public void delete(Long id);

    public List<Persona> findByPersonas(String buscar);
    
    public Page<Persona> findPersona(String nombre, Pageable pageable);
    
    List<Persona> buscarPersonaAutorizada(String documento, Date fechaNacimiento);
    
}