package bo.gob.presidencia.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.rrhhbackend.entities.Justificacion;

public interface IJustificacionDao extends JpaRepository<Justificacion, Long> {
    
}
