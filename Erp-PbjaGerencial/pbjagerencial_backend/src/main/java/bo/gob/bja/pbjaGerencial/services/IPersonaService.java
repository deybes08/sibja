package bo.gob.bja.pbjaGerencial.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.Persona;

public interface IPersonaService {

	public Persona findByPersonaBja(String busqueda);
	
    public Page<Persona> findAllPersonasBja(Pageable pageable, String busqueda);
}
