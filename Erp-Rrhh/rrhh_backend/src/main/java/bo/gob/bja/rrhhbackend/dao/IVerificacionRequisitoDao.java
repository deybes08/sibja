package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.VerificacionRequisito;

public interface IVerificacionRequisitoDao extends JpaRepository<VerificacionRequisito, Long> {
    
}
