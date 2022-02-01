package bo.gob.presidencia.registrarSistema.services;

import java.util.List;

import bo.gob.presidencia.registrarSistema.entities.Persona;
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
    
}