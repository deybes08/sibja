package bo.gob.bja.rrhhbackend.dao;

import bo.gob.bja.rrhhbackend.entities.RevisionPermiso;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IRevisionPermisoDao extends JpaRepository<RevisionPermiso, Long> {

    Page<RevisionPermiso> findAll(Pageable pageable);

    RevisionPermiso findByJustificacion_IdJustificacion(Long id);
}
