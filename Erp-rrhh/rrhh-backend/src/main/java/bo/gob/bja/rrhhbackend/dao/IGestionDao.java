package bo.gob.presidencia.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.rrhhbackend.entities.Gestion;

public interface IGestionDao extends JpaRepository<Gestion, Long> {
    
}
