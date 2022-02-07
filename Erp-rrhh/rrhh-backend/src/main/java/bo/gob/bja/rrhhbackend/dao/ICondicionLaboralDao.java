package bo.gob.presidencia.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.rrhhbackend.entities.CondicionLaboral;
import bo.gob.presidencia.rrhhbackend.entities.FilePersonal;

public interface ICondicionLaboralDao extends JpaRepository<CondicionLaboral, Long> {
    
    CondicionLaboral findByFilePersonalAndEstadoTrue(FilePersonal filepersonal);
}
