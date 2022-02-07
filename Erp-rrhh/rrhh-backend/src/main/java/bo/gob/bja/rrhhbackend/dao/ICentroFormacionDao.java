package bo.gob.presidencia.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.rrhhbackend.entities.CentroFormacion;

public interface ICentroFormacionDao extends JpaRepository<CentroFormacion, Long>{
    
}
