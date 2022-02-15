package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.Justificacion;

public interface IJustificacionDao extends JpaRepository<Justificacion, Long> {
    
}
