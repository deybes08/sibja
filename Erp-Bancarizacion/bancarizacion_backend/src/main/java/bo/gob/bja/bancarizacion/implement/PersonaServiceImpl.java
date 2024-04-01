package bo.gob.bja.bancarizacion.implement;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.bancarizacion.daoSecondary.IPersonaDao;
import bo.gob.bja.bancarizacion.entitiesSecondary.Persona;
import bo.gob.bja.bancarizacion.services.IPersonaService;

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
		personaDao.updatePersonaAbonoCuenta(id, codigoUnico, estado);
	}

    @Override
    @Transactional(readOnly = true)
	public List<Persona> observacionPersona(String carnet, Long codigoUnico) {
    	return personaDao.observacionPersona(carnet, codigoUnico);
	}

    @Override
    @Transactional
	public void updatePersonaDatosCuenta(Long id, Long codigoUnico, String cuentabancaria, String email, String celular,String tipoCuenta, LocalDate fechaBancarizacion) {
    	personaDao.updatePersonaDatosCuenta(id, codigoUnico, cuentabancaria, email, celular, tipoCuenta, fechaBancarizacion);
	}

    @Override
    @Transactional(readOnly = true)
	public Page<Persona> findAllPersonasSinAbonoCuentaDepartamento(Pageable pageable, String busqueda, String estado, String departamento) {
    	return personaDao.findAllPersonasSinAbonoCuentaDepartamento(pageable, busqueda, estado, departamento);
	}
	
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

	@Override
	public Persona findByPersonaBancarizacion(String busqueda) {
		return personaDao.findByPersonaBancarizacion(busqueda);
	}

	@Override
	public void updateMadre(String nroDocumento) {
		personaDao.updateMadre(nroDocumento);
	}

	@Override
	public void updateTutor(String nroDocumento) {
		personaDao.updateTutor(nroDocumento);
	}
}
