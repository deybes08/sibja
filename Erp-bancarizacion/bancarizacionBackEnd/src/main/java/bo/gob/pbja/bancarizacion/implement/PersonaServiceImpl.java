package bo.gob.pbja.bancarizacion.implement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.pbja.bancarizacion.daoSecondary.IPersonaDao;
import bo.gob.pbja.bancarizacion.entitiesSecondary.Persona;
import bo.gob.pbja.bancarizacion.services.IPersonaService;

@Service
public class PersonaServiceImpl implements IPersonaService{

	@Autowired
	private IPersonaDao personaDao;
	
    @Override
    @Transactional(readOnly = true)
	public Page<Persona> findAllPersonasSinAbonoCuenta(Pageable pageable, String busqueda, String estado) {
    	return personaDao.findAllPersonasSinAbonoCuenta(pageable, busqueda, estado);
	}

    @Override
    @Transactional
	public void updatePersonaAbonoCuenta(Long id, Long codigoUnico, String estado) {
		System.out.println(id.toString());
		System.out.println(codigoUnico.toString());
		System.out.println(estado.toString());
		personaDao.updatePersonaAbonoCuenta(id, codigoUnico, estado);
	}
	
}
