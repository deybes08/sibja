package bo.gob.presidencia.rrhhbackend.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.rrhhbackend.entities.ComisionEstudio;

public interface IComisionEstudioDao extends JpaRepository<ComisionEstudio, Long> {
    
    Page<ComisionEstudio> findByFilePersonalIdFilePersonal(Long idFilePersonal, Pageable pageable);
}
