package bo.gob.bja.registrarSistema.implement;

import java.util.List;

import bo.gob.bja.registrarSistema.dao.IPersonaDao;
import bo.gob.bja.registrarSistema.entities.Persona;
import bo.gob.bja.registrarSistema.services.IPersonaService;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * PersonaServiceImpl
 */
@Service
public class PersonaServiceImpl implements IPersonaService {

    @Autowired
    private IPersonaDao personaDao;

    @Override
    @Transactional(readOnly = true)
    public List<Persona> findAll() {
        return (List<Persona>) personaDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Persona findById(Long id) {
        return personaDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Persona save(Persona persona) {
        return personaDao.save(persona);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        personaDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Persona> findByPersonas(String buscar){
        return (List<Persona>) personaDao.findByPersonas(buscar);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Persona> findPersona(String nombre, Pageable pageable) {
        
        return personaDao.findPersona(nombre, pageable);
    }

    @Override
    public List<Persona> buscarPersonaAutorizada(String documento, Date fechaNacimiento) {
        return personaDao.buscarPersonaAutorizada(documento, fechaNacimiento);
    }
}