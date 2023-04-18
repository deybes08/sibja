package bo.gob.bja.suppv.dao;

import bo.gob.bja.suppv.entities.Persona;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IPersonaDao extends JpaRepository<Persona, Long> {

}
