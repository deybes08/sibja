package bo.gob.bja.suppv.dao;

import bo.gob.bja.suppv.entities.Persona;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IPersonaBaseDao<T extends Persona> extends JpaRepository<T, Long>  {
    
}
