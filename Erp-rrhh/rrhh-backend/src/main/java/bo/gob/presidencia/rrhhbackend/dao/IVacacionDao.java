package bo.gob.presidencia.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.rrhhbackend.entities.Vacacion;

public interface IVacacionDao extends JpaRepository<Vacacion, Long> {
    
}
