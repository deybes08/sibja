package bo.gob.bja.rrhhbackend.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.FilePersonal;
import bo.gob.bja.rrhhbackend.entities.Gestion;
import bo.gob.bja.rrhhbackend.entities.VerificacionRequisito;

public interface IVerificacionRequisitoDao extends JpaRepository<VerificacionRequisito, Long> {
    
    Page<VerificacionRequisito> findByFilePersonalAndGestion(FilePersonal filePersonal, Gestion gestion, Pageable page);

    List<VerificacionRequisito> findByFilePersonalAndGestion(FilePersonal filePersonal, Gestion gestion);
}
