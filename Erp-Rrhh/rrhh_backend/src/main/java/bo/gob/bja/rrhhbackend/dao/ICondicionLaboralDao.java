package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.CondicionLaboral;
import bo.gob.bja.rrhhbackend.entities.FilePersonal;

public interface ICondicionLaboralDao extends JpaRepository<CondicionLaboral, Long> {
    
    CondicionLaboral findByFilePersonalAndEstadoTrue(FilePersonal filepersonal);
}
