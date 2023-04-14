package bo.gob.bja.suppv22.implement;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv22.dao.IPersonaDao;
import bo.gob.bja.suppv22.entities.Persona;
import bo.gob.bja.suppv22.services.IPersonaService;

@Service
public class PersonaServiceImpl implements IPersonaService{
    
    @Autowired
    private IPersonaDao personaDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Persona> findAll(){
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
    public List<Persona> findPersonaBusqueda(String nroDocumento, String complemento, Date fechaNacimiento){
        return (List<Persona>) personaDao.findPersonaBusqueda(nroDocumento, complemento, fechaNacimiento);
    }
}
