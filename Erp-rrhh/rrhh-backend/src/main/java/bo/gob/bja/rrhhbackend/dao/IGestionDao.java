package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.Gestion;

public interface IGestionDao extends JpaRepository<Gestion, Long> {
    
}
