package bo.gob.bja.suppv22.implement;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv22.daoSecondary.IPersonaMadresDao;
import bo.gob.bja.suppv22.entitiesSecondary.PersonaMadres;
import bo.gob.bja.suppv22.services.IPersonaMadresService;

@Service
public class PersonaMadresServiceImpl implements IPersonaMadresService{

	@Autowired
	private IPersonaMadresDao personaDao;
	
    @Override
    @Transactional(readOnly = true)
	public Page<PersonaMadres> findAllPersonasSinAbonoCuenta(Pageable pageable, String busqueda, String estado) {
    	return personaDao.findAllPersonasSinAbonoCuenta(pageable, busqueda, estado);
	}

    @Override
    @Transactional
	public void updatePersonaAbonoCuenta(Long id, Long codigoUnico, String estado, String departamentoBancarizacion) {
		personaDao.updatePersonaAbonoCuenta(id, codigoUnico, estado, departamentoBancarizacion);
	}

    @Override
    @Transactional(readOnly = true)
	public List<PersonaMadres> observacionPersona(String carnet, Long codigoUnico) {
    	return personaDao.observacionPersona(carnet, codigoUnico);
	}

    @Override
    @Transactional
	public void updatePersonaDatosCuenta(Long id, Long codigoUnico, String cuentabancaria, String email, String celular,String tipoCuenta, LocalDate fechaBancarizacion) {
    	personaDao.updatePersonaDatosCuenta(id, codigoUnico, cuentabancaria, email, celular, tipoCuenta, fechaBancarizacion);
	}

    @Override
    @Transactional(readOnly = true)
	public Page<PersonaMadres> findAllPersonasSinAbonoCuentaDepartamento(Pageable pageable, String busqueda, String estado, String departamento) {
    	return personaDao.findAllPersonasSinAbonoCuentaDepartamento(pageable, busqueda, estado, departamento);
	}
	
}
