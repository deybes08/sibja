package bo.gob.pbja.bancarizacion.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.pbja.bancarizacion.entitiesSecondary.Persona;

public interface IPersonaService {

	public Page<Persona> findAllPersonasSinAbonoCuenta(Pageable pageable, String busqueda);

}
