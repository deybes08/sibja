package bo.gob.bja.buzon.services;

import bo.gob.bja.buzon.entitiesSecondary.Persona;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IPersonaService {

    public Page<Persona> findAllPersonasBja(Pageable pageable, String busqueda);
}
