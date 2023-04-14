package bo.gob.bja.pbjaGerencial.implement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbjaGerencial.daoSecondary.IPersonaDao;
import bo.gob.bja.pbjaGerencial.entitiesSecondary.Persona;
import bo.gob.bja.pbjaGerencial.services.IPersonaService;

@Service
public class PersonaServiceImpl implements IPersonaService{

	@Autowired
	private IPersonaDao personaDao;
	
	@Override
    @Transactional(readOnly = true)
	public Persona findByPersonaBja(String busqueda) {
        return personaDao.findByPersonaBja(busqueda);
	}

    @Override
    @Transactional(readOnly = true)
	public Page<Persona> findAllPersonasBja(Pageable pageable, String busqueda) {
    	return personaDao.findAllPersonasBja(pageable, busqueda);
	}
}
